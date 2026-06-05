import java.sql.*;
import java.util.Scanner;

public class AccommodationUnitCRUD {

    static Scanner sc = new Scanner(System.in);

    // ADD UNIT
    public static void addUnit() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO accommodation_units(hostel_id, unit_name, unit_type, capacity) VALUES (?, ?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            System.out.print("Enter Hostel ID: ");
            ps.setInt(1, sc.nextInt());

            sc.nextLine();

            System.out.print("Enter Unit Name: ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Unit Type (Room/Flat/Villa): ");
            String type = sc.nextLine();

            type = type.substring(0,1).toUpperCase() + type.substring(1).toLowerCase();
            ps.setString(3, type);

            System.out.print("Enter Capacity: ");
            ps.setInt(4, sc.nextInt());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Accommodation Unit Added!");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // VIEW UNITS
    public static void viewUnits() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "SELECT accommodation_units.unit_id, hostels.hostel_name, accommodation_units.unit_name, accommodation_units.unit_type, accommodation_units.capacity, accommodation_units.occupied_count, accommodation_units.status " +
                    "FROM accommodation_units " +
                    "JOIN hostels ON accommodation_units.hostel_id = hostels.hostel_id";

            Statement st = con.createStatement();

            query += " ORDER BY accommodation_units.unit_id";

            ResultSet rs = st.executeQuery(query);

            System.out.println("\n===== ACCOMMODATION UNITS =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("unit_id") + " | " +
                        rs.getString("hostel_name") + " | " +
                        rs.getString("unit_name") + " | " +
                        rs.getString("unit_type") + " | Capacity: " +
                        rs.getInt("capacity") + " | Occupied: " +
                        rs.getInt("occupied_count") + " | " +
                        rs.getString("status")
                );
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // UPDATE UNIT STATUS
    public static void updateUnitStatus() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Unit ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Status (Available/Full/Maintenance): ");
            String status = sc.nextLine();

            String query =
                    "UPDATE accommodation_units SET status = ? WHERE unit_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, status);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Unit Status Updated!");
            } else {
                System.out.println("Unit Not Found!");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // DELETE UNIT
    public static void deleteUnit() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Unit ID to Delete: ");
            int id = sc.nextInt();

            String query =
                    "DELETE FROM accommodation_units WHERE unit_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Unit Deleted!");
            } else {
                System.out.println("Unit Not Found!");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // MENU
    public static void main(String[] args) {

        while(true) {

            System.out.println("\n===== ACCOMMODATION UNIT MENU =====");

            System.out.println("1. Add Unit");
            System.out.println("2. View Units");
            System.out.println("3. Update Unit Status");
            System.out.println("4. Delete Unit");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:
                    addUnit();
                    break;

                case 2:
                    viewUnits();
                    break;

                case 3:
                    updateUnitStatus();
                    break;

                case 4:
                    deleteUnit();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}