import java.io.Serializable;

public class Booking implements Serializable {

    private static final long serialVersionUID = 1L;

    private String customerName;
    private int roomNumber;
    private String roomCategory;
    private double amountPaid;

    public Booking(String customerName, int roomNumber, String roomCategory, double amountPaid) {
        this.customerName = customerName;
        this.roomNumber = roomNumber;
        this.roomCategory = roomCategory;
        this.amountPaid = amountPaid;
    }

    public String getCustomerName() {
        return customerName;
    }

    public int getRoomNumber() {
        return roomNumber;
    }

    public String getRoomCategory() {
        return roomCategory;
    }

    public double getAmountPaid() {
        return amountPaid;
    }
}