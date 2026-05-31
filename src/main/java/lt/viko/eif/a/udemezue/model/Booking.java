package lt.viko.eif.a.udemezue.model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Represents a booking made by a customer for a specific room.
 *
 * @author A. Udemezue
 * @version 1.0
 */
public class Booking {
    private Long bookingId;
    private Customer customer;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int numberOfNights;
    private float totalPrice;
    private String bookingStatus; // "CONFIRMED", "CANCELLED", "CHECKED_IN", "CHECKED_OUT"

    /**
     * Default constructor.
     */
    public Booking() {}

    /**
     * Parameterized constructor for creating a booking.
     *
     * @param bookingId     unique booking identifier
     * @param customer      customer making the booking
     * @param room          room being booked
     * @param checkInDate   check-in date
     * @param checkOutDate  check-out date
     * @param bookingStatus current booking status
     */
    public Booking(Long bookingId, Customer customer, Room room,
                   LocalDate checkInDate, LocalDate checkOutDate, String bookingStatus) {
        this.bookingId = bookingId;
        this.customer = customer;
        this.room = room;
        this.checkInDate = checkInDate;
        this.checkOutDate = checkOutDate;
        this.numberOfNights = (int) (checkOutDate.toEpochDay() - checkInDate.toEpochDay());
        this.totalPrice = this.numberOfNights * room.getPricePerNight();
        this.bookingStatus = bookingStatus;
    }

    // Getters and Setters
    public Long getBookingId() { return bookingId; }
    public void setBookingId(Long bookingId) { this.bookingId = bookingId; }

    public Customer getCustomer() { return customer; }
    public void setCustomer(Customer customer) { this.customer = customer; }

    public Room getRoom() { return room; }
    public void setRoom(Room room) {
        this.room = room;
        recalculateTotal();
    }

    public LocalDate getCheckInDate() { return checkInDate; }
    public void setCheckInDate(LocalDate checkInDate) {
        this.checkInDate = checkInDate;
        recalculateTotal();
    }

    public LocalDate getCheckOutDate() { return checkOutDate; }
    public void setCheckOutDate(LocalDate checkOutDate) {
        this.checkOutDate = checkOutDate;
        recalculateTotal();
    }

    public int getNumberOfNights() { return numberOfNights; }

    public float getTotalPrice() { return totalPrice; }

    public String getBookingStatus() { return bookingStatus; }
    public void setBookingStatus(String bookingStatus) { this.bookingStatus = bookingStatus; }

    /**
     * Recalculates number of nights and total price based on current dates and room price.
     */
    private void recalculateTotal() {
        if (checkInDate != null && checkOutDate != null && room != null) {
            this.numberOfNights = (int) (checkOutDate.toEpochDay() - checkInDate.toEpochDay());
            this.totalPrice = this.numberOfNights * room.getPricePerNight();
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Booking booking = (Booking) o;
        return numberOfNights == booking.numberOfNights &&
                Float.compare(booking.totalPrice, totalPrice) == 0 &&
                Objects.equals(bookingId, booking.bookingId) &&
                Objects.equals(customer, booking.customer) &&
                Objects.equals(room, booking.room) &&
                Objects.equals(checkInDate, booking.checkInDate) &&
                Objects.equals(checkOutDate, booking.checkOutDate) &&
                Objects.equals(bookingStatus, booking.bookingStatus);
    }

    @Override
    public int hashCode() {
        return Objects.hash(bookingId, customer, room, checkInDate,
                checkOutDate, numberOfNights, totalPrice, bookingStatus);
    }

    @Override
    public String toString() {
        return String.format("Booking{id=%d, customer='%s %s', room=%d, total=%.2f}",
                bookingId, customer.getFirstName(), customer.getLastName(),
                room.getRoomNumber(), totalPrice);
    }
}