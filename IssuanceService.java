import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

public class IssuanceService {
    private List<Issuance> issuances;
    private InventoryService inventoryService;
    private QuotaPolicy quotaPolicy;

    public IssuanceService(InventoryService inventoryService, QuotaPolicy quotaPolicy) {
        this.issuances = new ArrayList<>();
        this.inventoryService = inventoryService;
        this.quotaPolicy = quotaPolicy;
    }

    public Issuance issueItems(Household h, HashMap<String, Integer> req, LocalDate date) {
        HashMap<String, Integer> issuedItems = new HashMap<>();

        for (String category : req.keySet()) {
            int qty = req.get(category);

            if (!quotaPolicy.withinQuota(h.getHouseholdId(), category, qty, date, h)) {
                System.out.println("Quota exceeded for category: " + category);
                continue;
            }

            if (inventoryService.stockByCategory(category) < qty) {
                System.out.println("Not enough stock for category: " + category);
                continue;
            }

            inventoryService.decrement(category, qty);
            issuedItems.put(category, qty);
        }

        Issuance issuance = new Issuance("ISS" + (issuances.size() + 1), h.getHouseholdId(), issuedItems);
        issuances.add(issuance);
        return issuance;
    }

    public List<Issuance> issuanceByHousehold(String householdId) {
        List<Issuance> result = new ArrayList<>();
        for (Issuance i : issuances) {
            if (i.getHouseholdId().equalsIgnoreCase(householdId)) {
                result.add(i);
            }
        }
        return result;
    }

    public List<Issuance> allIssuances() {
        return issuances;
    }
}
