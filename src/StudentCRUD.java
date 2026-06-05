import java.sql.*;
import java.util.Scanner;

public class StudentCRUD {

    static Scanner sc = new Scanner(System.in);

    // ADD STUDENT
    public static void addStudent() {

        try {

            Connection con = DBConnection.getConnection();

            String query =
                    "INSERT INTO students(name, gender, department, year_of_study, phone, email) VALUES (?, ?, ?, ?, ?, ?)";

            PreparedStatement ps =
                    con.prepareStatement(query);

            System.out.print("Enter Name: ");
            ps.setString(1, sc.nextLine());

            System.out.print("Enter Gender (Male/Female): ");
            ps.setString(2, sc.nextLine());

            System.out.print("Enter Department: ");
            ps.setString(3, sc.nextLine());

            System.out.print("Enter Year: ");
            ps.setInt(4, sc.nextInt());

            sc.nextLine();

            System.out.print("Enter Phone: ");
            ps.setString(5, sc.nextLine());

            System.out.print("Enter Email: ");
            ps.setString(6, sc.nextLine());

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Student Added Successfully!");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // VIEW STUDENTS
    public static void viewStudents() {

        try {

            Connection con = DBConnection.getConnection();

            Statement st = con.createStatement();

            ResultSet rs =
                    st.executeQuery("SELECT * FROM students");

            System.out.println("\n===== STUDENT LIST =====");

            while(rs.next()) {

                System.out.println(
                    rs.getInt("student_id") + " | " +
                    rs.getString("name") + " | " +
                    rs.getString("gender") + " | " +
                    rs.getString("department") + " | " +
                    rs.getInt("year_of_study") + " | " +
                    rs.getString("phone") + " | " +
                    rs.getString("email")
                );
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // UPDATE STUDENT
    public static void updateStudent() {

    try {

        Connection con = DBConnection.getConnection();

        System.out.print("Enter Student ID to Update: ");
        int id = sc.nextInt();

        sc.nextLine();

        System.out.print("Enter New Phone: ");
        String phone = sc.nextLine();

        System.out.print("Enter New Email: ");
        String email = sc.nextLine();

        String query = "UPDATE students SET phone = ?, email = ? WHERE student_id = ?";

        PreparedStatement ps = con.prepareStatement(query);

        ps.setString(1, phone);
        ps.setString(2, email);
        ps.setInt(3, id);

        int rows = ps.executeUpdate();

        if(rows > 0) {
            System.out.println("Student Updated!");
        } else {
            System.out.println("Student Not Found!");
        }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // DELETE STUDENT
    public static void deleteStudent() {

        try {

            Connection con = DBConnection.getConnection();

            System.out.print("Enter Student ID to Delete: ");
            int id = sc.nextInt();

            String query =
                    "DELETE FROM students WHERE student_id = ?";

            PreparedStatement ps =
                    con.prepareStatement(query);

            ps.setInt(1, id);

            int rows = ps.executeUpdate();

            if(rows > 0) {
                System.out.println("Student Deleted!");
            } else {
                System.out.println("Student Not Found!");
            }

        } catch(Exception e) {
            System.out.println(e);
        }
    }

    // MENU
    public static void main(String[] args) {

        while(true) {

            System.out.println("\n===== STUDENT CRUD MENU =====");

            System.out.println("1. Add Student");
            System.out.println("2. View Students");
            System.out.println("3. Update Student");
            System.out.println("4. Delete Student");
            System.out.println("5. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch(choice) {

                case 1:
                    addStudent();
                    break;

                case 2:
                    viewStudents();
                    break;

                case 3:
                    updateStudent();
                    break;

                case 4:
                    deleteStudent();
                    break;

                case 5:
                    return;
                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}