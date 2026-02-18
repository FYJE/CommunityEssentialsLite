import java.time.LocalDate;
import java.util.HashMap;

public class Donation {
    private String donationId;
    private String donorName;
    private LocalDate receivedDate;
    private HashMap<String, Integer> items; 

    public Donation(String donationId, String donorName, HashMap<String, Integer> items) {
        this.donationId = donationId;
        this.donorName = donorName;
        this.receivedDate = LocalDate.now();
        this.items = items;
    }

    public String getDonationId() {
        return donationId;
    }

    public String getDonorName() {
        return donorName;
    }

    public LocalDate getReceivedDate() {
        return receivedDate;
    }

    public HashMap<String, Integer> getItems() {
        return items;
    }

    @Override
    public String toString() {
        return "Donation ID: " + donationId +
               "\nDonor: " + donorName +
               "\nReceived: " + receivedDate +
               "\nItems: " + items.toString();
    }
}
