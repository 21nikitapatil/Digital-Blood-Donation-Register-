import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int choice;
        do {
            System.out.println("\n== Digital Blood Donation Register ==");
            System.out.println("1. Register Donor");
            System.out.println("2. Request Blood");
            System.out.println("3. Find Matches");
            System.out.println("0. Exit");
            System.out.print("Choice: ");
            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Age: ");
                    int age = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Blood Group: ");
                    String bloodGroup = sc.nextLine();
                    System.out.print("Contact: ");
                    String contact = sc.nextLine();
                    System.out.print("Location: ");
                    String location = sc.nextLine();
                    Donor.register(name, age, bloodGroup, contact, location);
                    break;
                case 2:
                    System.out.print("Name: ");
                    String reqName = sc.nextLine();
                    System.out.print("Blood Group: ");
                    String reqGroup = sc.nextLine();
                    System.out.print("Contact: ");
                    String reqContact = sc.nextLine();
                    System.out.print("Location: ");
                    String reqLocation = sc.nextLine();
                    Requestor.addRequest(reqName, reqGroup, reqContact, reqLocation);
                    break;
                case 3:
                    System.out.print("Enter Required Blood Group: ");
                    String bg = sc.nextLine();
                    System.out.print("Enter Your Location: ");
                    String loc = sc.nextLine();
                    Requestor.findMatches(bg, loc);
                    break;
                case 0:
                    System.out.println("Exiting...");
                    break;
                default:
                    System.out.println("Invalid input.");
            }

        } while (choice != 0);
        sc.close();
    }
}