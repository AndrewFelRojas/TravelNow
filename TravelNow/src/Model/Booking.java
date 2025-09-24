package Model;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Booking {
    private String bookingId;
    private LocalDate bookingDate;
    private LocalDate travelDate;
    private Client client;
    private List<TravelPackage> packages;
    private PaymentMethod paymentMethod;

    public Booking(String bookingId, LocalDate travelDate, Client client) {
        this.bookingId = bookingId;
        this.bookingDate = LocalDate.now();
        this.travelDate = travelDate;
        this.client = client;
        this.packages = new ArrayList<>();
    }
    
    public String getBookingId() {
		return bookingId;
	}

	public void setBookingId(String bookingId) {
		this.bookingId = bookingId;
	}

	public LocalDate getBookingDate() {
		return bookingDate;
	}

	public void setBookingDate(LocalDate bookingDate) {
		this.bookingDate = bookingDate;
	}

	public LocalDate getTravelDate() {
		return travelDate;
	}

	public void setTravelDate(LocalDate travelDate) {
		this.travelDate = travelDate;
	}

	public Client getClient() {
		return client;
	}

	public void setClient(Client client) {
		this.client = client;
	}

	public List<TravelPackage> getPackages() {
		return packages;
	}

	public void setPackages(List<TravelPackage> packages) {
		this.packages = packages;
	}

	public PaymentMethod getPaymentMethod() {
		return paymentMethod;
	}

	public void addPackage(TravelPackage travelPackage) {
        if (travelPackage.reduceAvailability()) {
            packages.add(travelPackage);
        } else {
            System.out.println("No availability for package: " + travelPackage.getDestination());
        }
    }

    public double calculateTotalCost() {
        return packages.stream().mapToDouble(TravelPackage::getBasePrice).sum();
    }

    public void showBooking() {
        System.out.println("Booking: " + bookingId + " | Travel Date: " + travelDate);
        System.out.println("Client: " + client.getName());
        System.out.println("Packages:");
        for (TravelPackage p : packages) {
            p.showPackage();
        }
        System.out.println("Total Cost: $" + calculateTotalCost());
    }

    public void setPaymentMethod(PaymentMethod method) {
        this.paymentMethod = method;
    }
}