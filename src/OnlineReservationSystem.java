import java.util.*;

class Reservation {
    static int pnrCounter = 1000;
    int pnr;
    String name, trainName, from, to, classType, date;
    int trainNumber;

    Reservation(String name, int trainNumber, String trainName, String classType, String date, String from, String to) {
        this.pnr = ++pnrCounter;
        this.name = name;
        this.trainNumber = trainNumber;
        this.trainName = trainName;
        this.classType = classType;
        this.date = date;
        this.from = from;
        this.to = to;
    }

    public String toString() {
        return "PNR: " + pnr + "\nName: " + name + "\nTrain No: " + trainNumber + "\nTrain Name: " + trainName +
                "\nClass: " + classType + "\nDate: " + date + "\nFrom: " + from + "\nTo: " + to;
    }
}

public class OnlineReservationSystem {
    static Map<String, String> users = new HashMap<>();
    static List<Reservation> reservations = new ArrayList<>();
    // Map train numbers to train names
    static Map<Integer, String> trainData = Map.of(12345, "Rajdhani Express", 56789, "Shatabdi Express", 98765, "Duronto Express");

    public static void main(String[] args) {
        // Create a sample user
        users.put("user1", "pass1");
        Scanner scanner = new Scanner(System.in);

        System.out.println("Welcome to the Online Reservation System");
        // Login
        boolean loggedIn = false;
        while (!loggedIn) {
            System.out.print("Enter User ID: ");
            String uid = scanner.nextLine();
            System.out.print("Enter Password: ");
            String pwd = scanner.nextLine();
            if (users.containsKey(uid) && users.get(uid).equals(pwd)) {
                loggedIn = true;
                System.out.println("Login successful.\n");
            } else {
                System.out.println("Invalid credentials, try again.");
            }
        }

        int choice;
        do {
            System.out.println("\n--- Main Menu ---\n1. Reserve Ticket\n2. Cancel Ticket\n3. View My Reservations\n4. Logout");
            System.out.print("Enter your choice: ");
            choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    reserveTicket(scanner);
                    break;
                case 2:
                    cancelTicket(scanner);
                    break;
                case 3:
                    viewReservations();
                    break;
                case 4:
                    System.out.println("Thank you for using the Online Reservation System.");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 4);
        scanner.close();
    }

    // Reservation
    static void reserveTicket(Scanner scanner) {
        System.out.print("Enter Name: ");
        String name = scanner.nextLine();
        System.out.print("Available Trains:\n");
        trainData.forEach((k, v) -> System.out.println("    " + k + ": " + v));
        System.out.print("Enter Train Number: ");
        int tno = Integer.parseInt(scanner.nextLine());
        String tname = trainData.getOrDefault(tno, "Unknown");
        if (tname.equals("Unknown")) {
            System.out.println("Train not found.");
            return;
        }
        System.out.print("Enter Class Type (1A/2A/3A/SL): ");
        String classType = scanner.nextLine();
        System.out.print("Enter Date of Journey (dd-mm-yyyy): ");
        String date = scanner.nextLine();
        System.out.print("Enter From: ");
        String from = scanner.nextLine();
        System.out.print("Enter To: ");
        String to = scanner.nextLine();

        Reservation r = new Reservation(name, tno, tname, classType, date, from, to);
        reservations.add(r);
        System.out.println("Reservation successful! Your PNR is: " + r.pnr);
    }

    // Cancellation
    static void cancelTicket(Scanner scanner) {
        System.out.print("Enter your PNR number to cancel: ");
        int pnr = Integer.parseInt(scanner.nextLine());
        Reservation found = null;
        for (Reservation r : reservations) {
            if (r.pnr == pnr) {
                found = r;
                break;
            }
        }
        if (found != null) {
            System.out.println("Reservation Details:\n" + found.toString());
            System.out.print("Confirm cancellation? (yes/no): ");
            if (scanner.nextLine().equalsIgnoreCase("yes")) {
                reservations.remove(found);
                System.out.println("Reservation cancelled.");
            } else {
                System.out.println("Cancellation aborted.");
            }
        } else {
            System.out.println("PNR not found.");
        }
    }

    // View all reservations
    static void viewReservations() {
        if (reservations.isEmpty()) {
            System.out.println("No reservations found.");
        } else {
            for (Reservation r : reservations) {
                System.out.println("\n" + r.toString());
            }
        }
    }
}
