import java.sql.*;
import java.util.Scanner;

public class AllocationSystem {

    static Scanner sc = new Scanner(System.in);

    // ALLOCATE STUDENT
    public static void allocateStudent() {

        try {

            Connection con = DBConnection.getConnection();

            // SHOW AVAILABLE UNITS

            String displayUnits =
                "SELECT accommodation_units.unit_id, hostels.hostel_name, accommodation_units.unit_name, accommodation_units.capacity, accommodation_units.occupied_count " +
                "FROM accommodation_units " +
                "JOIN hostels ON accommodation_units.hostel_id = hostels.hostel_id " +
                "WHERE accommodation_units.status = 'Available' " +
                "ORDER BY accommodation_units.unit_id";

            Statement st =
                con.createStatement();

            ResultSet availableUnits =
                st.executeQuery(displayUnits);

            System.out.println("\n===== AVAILABLE UNITS =====");

            while(availableUnits.next()) {
            
            System.out.println(
                    availableUnits.getInt("unit_id") + " | " +
                    availableUnits.getString("hostel_name") + " | " +
                    availableUnits.getString("unit_name") + " | Capacity: " +
                    availableUnits.getInt("capacity") + " | Occupied: " +
                    availableUnits.getInt("occupied_count")
            );
}


            // STUDENT ID
            System.out.print("Enter Student ID: ");
            int studentId = sc.nextInt();

            // UNIT ID
            System.out.print("Enter Unit ID: ");
            int unitId = sc.nextInt();

            // CHECK IF STUDENT ALREADY HAS ACTIVE ALLOCATION
            String checkAllocation =
                    "SELECT * FROM allocations WHERE student_id = ? AND status = 'Active'";

            PreparedStatement ps1 =
                    con.prepareStatement(checkAllocation);

            ps1.setInt(1, studentId);

            ResultSet rs1 = ps1.executeQuery();

            if(rs1.next()) {

                System.out.println("Student already allocated!");
                return;
            }

            // GET STUDENT GENDER
            String studentQuery =
                    "SELECT gender FROM students WHERE student_id = ?";

            PreparedStatement ps2 =
                    con.prepareStatement(studentQuery);

            ps2.setInt(1, studentId);

            ResultSet rs2 = ps2.executeQuery();

            if(!rs2.next()) {

                System.out.println("Student not found!");
                return;
            }

            String studentGender =
                    rs2.getString("gender");

            // GET UNIT + HOSTEL DETAILS
            String unitQuery =
                    "SELECT accommodation_units.capacity, accommodation_units.occupied_count, accommodation_units.status, hostels.gender_type " +
                    "FROM accommodation_units " +
                    "JOIN hostels ON accommodation_units.hostel_id = hostels.hostel_id " +
                    "WHERE accommodation_units.unit_id = ?";

            PreparedStatement ps3 =
                    con.prepareStatement(unitQuery);

            ps3.setInt(1, unitId);

            ResultSet rs3 = ps3.executeQuery();

            if(!rs3.next()) {

                System.out.println("Accommodation Unit not found!");
                return;
            }

            int capacity =
                    rs3.getInt("capacity");

            int occupied =
                    rs3.getInt("occupied_count");

            String status =
                    rs3.getString("status");

            String hostelGender =
                    rs3.getString("gender_type");

            // CHECK STATUS
            if(status.equalsIgnoreCase("Full")) {

                System.out.println("Accommodation Unit Full!");
                return;
            }

            // CHECK CAPACITY
            if(occupied >= capacity) {

                System.out.println("No space available!");
                return;
            }

            // GENDER VALIDATION
            if(hostelGender.equalsIgnoreCase("Boys")
                    && studentGender.equalsIgnoreCase("Female")) {

                System.out.println("Girls cannot be allocated to boys hostel!");
                return;
            }

            if(hostelGender.equalsIgnoreCase("Girls")
                    && studentGender.equalsIgnoreCase("Male")) {

                System.out.println("Boys cannot be allocated to girls hostel!");
                return;
            }

            // INSERT ALLOCATION
            String insertQuery =
                    "INSERT INTO allocations(student_id, unit_id, allocation_date) VALUES (?, ?, CURDATE())";

            PreparedStatement ps4 =
                    con.prepareStatement(insertQuery);

            ps4.setInt(1, studentId);
            ps4.setInt(2, unitId);

            int rows = ps4.executeUpdate();

            if(rows > 0) {

                // UPDATE OCCUPIED COUNT
                String updateOccupancy =
                    "UPDATE accommodation_units " +
                    "SET occupied_count = GREATEST(occupied_count - 1, 0), " +
                    "status = 'Available' " +
                    "WHERE unit_id = ?";

                PreparedStatement ps5 =
                        con.prepareStatement(updateOccupancy);

                ps5.setInt(1, unitId);

                ps5.executeUpdate();

                // AUTO UPDATE STATUS IF FULL
                if((occupied + 1) == capacity) {

                    String fullQuery =
                            "UPDATE accommodation_units SET status = 'Full' WHERE unit_id = ?";

                    PreparedStatement ps6 =
                            con.prepareStatement(fullQuery);

                    ps6.setInt(1, unitId);

                    ps6.executeUpdate();
                }

                System.out.println("Student Allocated Successfully!");
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // VIEW ALLOCATIONS
    public static void viewAllocations() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
            "SELECT allocations.allocation_id, students.name, hostels.hostel_name, accommodation_units.unit_name, allocations.allocation_date, allocations.status " +
            "FROM allocations " +
            "JOIN students ON allocations.student_id = students.student_id " +
            "JOIN accommodation_units ON allocations.unit_id = accommodation_units.unit_id " +
            "JOIN hostels ON accommodation_units.hostel_id = hostels.hostel_id " +
            "WHERE allocations.status = 'Active' " +
            "ORDER BY allocations.allocation_id";

            Statement st =
                    con.createStatement();

            ResultSet rs =
                    st.executeQuery(query);

            System.out.println("\n===== ALLOCATIONS =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("allocation_id") + " | " +
                        rs.getString("name") + " | " +
                        rs.getString("hostel_name") + " | " +
                        rs.getString("unit_name") + " | " +
                        rs.getDate("allocation_date") + " | " +
                        rs.getString("status")
                );
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // REMOVE ALLOCATION
    public static void removeAllocation() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Allocation ID: ");
            int allocationId = sc.nextInt();

            // GET UNIT ID
            String getUnit =
                "SELECT unit_id FROM allocations WHERE allocation_id = ? AND status = 'Active'";

            PreparedStatement ps1 =
                    con.prepareStatement(getUnit);

            ps1.setInt(1, allocationId);

            ResultSet rs =
                    ps1.executeQuery();

            if(!rs.next()) {

                System.out.println("Allocation not found!");
                return;
            }

            int unitId =
                    rs.getInt("unit_id");

            // REMOVE ALLOCATION
            String removeQuery =
                    "UPDATE allocations SET status = 'Removed' WHERE allocation_id = ?";

            PreparedStatement ps2 =
                    con.prepareStatement(removeQuery);

            ps2.setInt(1, allocationId);

            int rows =
                    ps2.executeUpdate();

            if(rows > 0) {

                // REDUCE OCCUPANCY
                String updateOccupancy =
                        "UPDATE accommodation_units SET occupied_count = occupied_count - 1, status = 'Available' WHERE unit_id = ?";

                PreparedStatement ps3 =
                        con.prepareStatement(updateOccupancy);

                ps3.setInt(1, unitId);

                ps3.executeUpdate();

                System.out.println("Allocation Removed!");
            }

        } catch(Exception e) {

            System.out.println(e);
        }
    }

    // MENU
    public static void main(String[] args) {

        while(true) {

            System.out.println("\n===== ALLOCATION SYSTEM =====");

            System.out.println("1. Allocate Student");
            System.out.println("2. View Allocations");
            System.out.println("3. Remove Allocation");
            System.out.println("4. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    allocateStudent();
                    break;

                case 2:
                    viewAllocations();
                    break;

                case 3:
                    removeAllocation();
                    break;

                case 4:
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}