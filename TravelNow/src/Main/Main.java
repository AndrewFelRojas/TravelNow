package Main;

import Model.*;
import Util.*;

import java.time.LocalDate;
import java.util.*;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final List<Client> clients = new ArrayList<>();
    private static List<TravelPackage> packages;

    public static void main(String[] args) {
        packages = TravelDataManager.loadPackages("C:\\Users\\andres\\eclipse-workspace\\TravelNow\\src\\viajesDisponibles.txt");
        System.out.println("Welcome to TravelNow!");

        boolean running = true;
        while (running) {
            System.out.println("\n--- Main Menu ---");
            System.out.println("1. Register new client");
            System.out.println("2. Create booking");
            System.out.println("3. Show bookings");
            System.out.println("0. Exit");
            System.out.print("Choose an option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (option) {
                case 1 -> registerClient();
                case 2 -> createBooking();
                case 3 -> showAllBookings();
                case 0 -> {
                    System.out.println("Goodbye!");
                    running = false;
                }
                default -> System.out.println("Invalid option.");
            }
        }
    }

    private static void registerClient() {
        System.out.print("Client ID: ");
        String id = scanner.nextLine();
        System.out.print("Name: ");
        String name = scanner.nextLine();
        System.out.print("Email: ");
        String email = scanner.nextLine();
        System.out.print("Phone: ");
        String phone = scanner.nextLine();

        Client client = new Client(id, name, email, phone);
        clients.add(client);
        System.out.println("Client registered successfully.");
    }

    private static void createBooking() {
        if (clients.isEmpty()) {
            System.out.println("No clients registered.");
            return;
        }

        System.out.print("Enter client ID: ");
        String clientId = scanner.nextLine();
        Client client = findClientById(clientId);
        if (client == null) {
            System.out.println("Client not found.");
            return;
        }

        System.out.print("Enter booking ID: ");
        String bookingId = scanner.nextLine();
        System.out.print("Enter travel date (YYYY-MM-DD): ");
        LocalDate travelDate = LocalDate.parse(scanner.nextLine());

        Booking booking = new Booking(bookingId, travelDate, client);

        boolean addingPackages = true;
        while (addingPackages) {
            System.out.println("\nAvailable packages:");
            for (TravelPackage p : packages) {
                p.showPackage();
            }

            System.out.print("Enter package ID to add (or 'done' to finish): ");
            String pkgId = scanner.nextLine();
            if (pkgId.equalsIgnoreCase("done")) {
                addingPackages = false;
            } else {
                TravelPackage selected = findPackageById(pkgId);
                if (selected != null) {
                    booking.addPackage(selected);
                } else {
                    System.out.println("Package not found.");
                }
            }
        }

        double total = booking.calculateTotalCost();
        System.out.println("Total cost: $" + total);
        PaymentMethod payment = choosePaymentMethod(total);
        booking.setPaymentMethod(payment);
        client.addBooking(booking);

        System.out.println("Booking created successfully.");
        booking.showBooking();
        // Optional: save to file here
    }

    private static PaymentMethod choosePaymentMethod(double amount) {
        System.out.println("\nChoose payment method:");
        System.out.println("1. Credit Card");
        System.out.println("2. Bank Transfer");
        int choice = scanner.nextInt();
        scanner.nextLine(); // consume newline

        if (choice == 1) {
            System.out.print("Card number: ");
            String cardNumber = scanner.nextLine();
            System.out.print("Card holder: ");
            String cardHolder = scanner.nextLine();
            System.out.print("Expiration date (MM/YY): ");
            String expiration = scanner.nextLine();
            return new CreditCard(UUID.randomUUID().toString(), amount, cardNumber, cardHolder, expiration);
        } else {
            System.out.print("Bank name: ");
            String bank = scanner.nextLine();
            System.out.print("Account number: ");
            String account = scanner.nextLine();
            return new BankTransfer(UUID.randomUUID().toString(), amount, bank, account);
        }
    }

    private static void showAllBookings() {
        if (clients.isEmpty()) {
            System.out.println("No clients registered.");
            return;
        }

        for (Client c : clients) {
            System.out.println("\nClient: " + c.getName());
            c.showBookings();
        }
    }

    private static Client findClientById(String id) {
        for (Client c : clients) {
            if (c.getId().equalsIgnoreCase(id)) {
                return c;
            }
        }
        return null;
    }

    private static TravelPackage findPackageById(String id) {
        for (TravelPackage p : packages) {
            if (p.getPackageId().equalsIgnoreCase(id)) {
                return p;
            }
        }
        return null;
    }
}