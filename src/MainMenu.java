import java.util.Scanner;

public class MainMenu {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {

        while(true) {

            System.out.println("\n==================================");
            System.out.println(" RESIDENTIAL ALLOCATION SYSTEM");
            System.out.println("==================================");

            System.out.println("1. Student Management");
            System.out.println("2. Hostel Management");
            System.out.println("3. Accommodation Unit Management");
            System.out.println("4. Allocation System");
            System.out.println("5. Exit");

            System.out.print("\nEnter Choice: ");

            int choice = sc.nextInt();

            switch(choice) {

                case 1:
                    StudentCRUD.main(null);
                    break;

                case 2:
                    HostelCRUD.main(null);
                    break;

                case 3:
                    AccommodationUnitCRUD.main(null);
                    break;

                case 4:
                    AllocationSystem.main(null);
                    break;

                case 5:
                    System.out.println("Exiting System...");
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice!");
            }
        }
    }
}