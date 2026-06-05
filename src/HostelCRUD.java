import java.sql.*;
import java.util.Scanner;

public class HostelCRUD {

    static Scanner sc = new Scanner(System.in);

    // ADD HOSTEL
    public static void addHostel() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO hostels(hostel_name, gender_type, hostel_structure) VALUES (?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            System.out.print("Enter Hostel Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter Gender Type (Boys/Girls/Both): ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Hostel Structure: ");
            ps.setString(3, sc.nextLine());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Hostel Added Successfully!");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // VIEW HOSTELS
    public static void viewHostels() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM hostels");

            System.out.println("\n===== HOSTEL LIST =====");

            while(rs.next()) {

                System.out.println(
                        rs.getInt("hostel_id") + " | " +
                        rs.getString("hostel_name") + " | " +
                        rs.getString("gender_type") + " | " +
                        rs.getString("hostel_structure")
                );
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // UPDATE HOSTEL
    public static void updateHostel() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Hostel ID to Update: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter New Hostel Structure: ");
            String structure = sc.nextLine();

            String query =
                    "UPDATE hostels SET hostel_structure = ? WHERE hostel_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setString(1, structure);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Hostel Updated!");
            } else {
                System.out.println("Hostel Not Found!");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // DELETE HOSTEL
    public static void deleteHostel() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Hostel ID to Delete: ");
            int id = sc.nextInt();

            String query =
                    "DELETE FROM hostels WHERE hostel_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Hostel Deleted!");
            } else {
                System.out.println("Hostel Not Found!");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // MENU
    public static void main(String[] args) {

        while(true) {

            System.out.println("\n===== HOSTEL CRUD MENU =====");

            System.out.println("1. Add Hostel");
            System.out.println("2. View Hostels");
            System.out.println("3. Update Hostel");
            System.out.println("4. Delete Hostel");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:
                    addHostel();
                    break;

                case 2:
                    viewHostels();
                    break;

                case 3:
                    updateHostel();
                    break;

                case 4:
                    deleteHostel();
                    break;

                case 5:
                    return;

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}