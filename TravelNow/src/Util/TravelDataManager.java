package Util;

import Model.*;
import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class TravelDataManager {

    public static List<TravelPackage> loadPackages(String fileName) {
        List<TravelPackage> packages = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            reader.readLine(); // Skip header
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                if (parts.length != 4) continue;

                String id = parts[0].trim();
                String destination = parts[1].trim();
                double price = Double.parseDouble(parts[2].trim());
                int quantity = Integer.parseInt(parts[3].trim());

                packages.add(new TravelPackage(id, destination, price, quantity));
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Error loading packages: " + e.getMessage());
        }

        return packages;
    }

    public static void saveBooking(Booking booking, String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("src/util/" + fileName, true))) {
            String bookingId = booking.getBookingId();
            String clientId = booking.getClient().getId();
            String clientName = booking.getClient().getName();
            String travelDate = booking.getTravelDate().toString();
            String packageIds = booking.getPackages().stream()
                    .map(TravelPackage::getPackageId)
                    .collect(Collectors.joining(","));
            double totalCost = booking.calculateTotalCost();
            String paymentType = (booking.getPaymentMethod() instanceof CreditCard) ? "CreditCard" : "BankTransfer";

            String line = String.join(";", bookingId, clientId, clientName, travelDate, packageIds,
                    String.valueOf(totalCost), paymentType);

            writer.write(line);
            writer.newLine();
            System.out.println("Booking saved to file.");
        } catch (IOException e) {
            System.out.println("Error saving booking: " + e.getMessage());
        }
    }
}