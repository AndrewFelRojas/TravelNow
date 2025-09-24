package Model;

import java.util.ArrayList;
import java.util.List;

public class Client {
    private String id;
    private String name;
    private String email;
    private String phone;
    private List<Booking> bookings;

    public Client(String id, String name, String email, String phone) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.bookings = new ArrayList<>();
    }
    
    public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getPhone() {
		return phone;
	}

	public void setPhone(String phone) {
		this.phone = phone;
	}

	public List<Booking> getBookings() {
		return bookings;
	}

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}
	//metodos
	public void addBooking(Booking booking) {
        bookings.add(booking);
    }

    public void showBookings() {
        for (Booking b : bookings) {
            b.showBooking();
        }
    }


}