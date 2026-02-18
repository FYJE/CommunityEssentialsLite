import java.time.LocalDate;
import java.util.HashMap;

public class Issuance {
    private String issuanceId;
    private String householdId;
    private LocalDate date;
    private HashMap<String, Integer> items;

    public Issuance(String issuanceId, String householdId, HashMap<String, Integer> items) {
        this.issuanceId = issuanceId;
        this.householdId = householdId;
        this.date = LocalDate.now();
        this.items = items;
    }

    public String getIssuanceId() {
        return issuanceId;
    }

    public String getHouseholdId() {
        return householdId;
    }

    public LocalDate getDate() {
        return date;
    }

    public HashMap<String, Integer> getItems() {
        return items;
    }

    @Override
    public String toString() {
        return "Issuance ID: " + issuanceId +
               "\nHousehold ID: " + householdId +
               "\nDate: " + date +
               "\nItems Issued: " + items.toString();
    }
}
