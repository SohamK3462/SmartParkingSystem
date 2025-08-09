

import com.parking.entites.ParkingDetails;
import com.parking.exceptions.*;
import com.parking.managers.ParkingLotManager;
import com.parking.roles.AdminRole;
import com.parking.roles.UserRole;

import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        ParkingLotManager manager = new ParkingLotManager(10); // 10 slots
        AdminRole admin = new AdminRole(manager);
        UserRole user = new UserRole(manager);

        Scanner sc = new Scanner(System.in);
        boolean running = true;
        System.out.println("Smart Parking Management System (Demo)");

        while (running) {
            System.out.println("\nChoose role: 1-Admin 2-User 0-Exit");
            String r = sc.nextLine().trim();
            try {
                switch (r) {
                    case "1":
                        adminMenu(admin, sc);
                        break;
                    case "2":
                        userMenu(user, sc);
                        break;
                    case "0":
                        running = false;
                        break;
                    default:
                        System.out.println("Unknown option");
                }
            } catch (Exception ex) {
                System.out.println("Error: " + ex.getMessage());
            }
        }

        System.out.println("Bye.");
        sc.close();
    }

    private static void adminMenu(AdminRole admin, Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\nAdmin: 1-View Parked 2-Report 0-Back");
            String c = sc.nextLine().trim();
            switch (c) {
                case "1":
                    admin.viewCurrentlyParked();
                    break;
                case "2":
                    admin.generateReport();
                    break;
                case "0":
                    back = true;
                    break;
                default:
                    System.out.println("Unknown option");
            }
        }
    }

    private static void userMenu(UserRole user, Scanner sc) {
        boolean back = false;
        while (!back) {
            System.out.println("\nUser: 1-Park 2-Unpark 3-ViewHistory 0-Back");
            String c = sc.nextLine().trim();
            try {
                switch (c) {
                    case "1":
                        System.out.print("Vehicle Type (2W/4W/E): ");
                        String type = sc.nextLine().trim();
                        System.out.print("Vehicle Number (e.g. MH12AB1234): ");
                        String vnum = sc.nextLine().trim().toUpperCase();
                        System.out.print("Owner Name: ");
                        String owner = sc.nextLine().trim();
                        System.out.print("Mobile (10 digits): ");
                        String mob = sc.nextLine().trim();
                        ParkingDetails added = user.park(type, vnum, owner, mob);
                        System.out.println("Vehicle added: " + added);
                        break;
                    case "2":
                        System.out.print("Vehicle Number to unpark: ");
                        String vn = sc.nextLine().trim().toUpperCase();
                        ParkingDetails pd = user.unpark(vn);
                        System.out.println("Vehicle exited: " + pd.toString());
                        break;
                    case "3":
                        System.out.print("Vehicle Number to view history: ");
                        String v = sc.nextLine().trim().toUpperCase();
                        List<ParkingDetails> hist = user.viewHistory(v);
                        if (hist.isEmpty()) System.out.println("No history.");
                        else hist.forEach(System.out::println);
                        break;
                    case "0":
                        back = true;
                        break;
                    default:
                        System.out.println("Unknown option");
                }
            } catch (InvalidVehicleNumberException | InvalidMobileNumberException | ParkingLotFullException | VehicleNotFoundException | IllegalArgumentException ex) {
                System.out.println("Error: " + ex.getMessage());
            } catch (Exception ex) {
                System.out.println("Unexpected error: " + ex.getMessage());
            }
        }
    }
}