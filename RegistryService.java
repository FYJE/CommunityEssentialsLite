import java.util.ArrayList;
import java.util.List;

public class RegistryService {
    private List<Household> households;

    public RegistryService() {
        this.households = new ArrayList<>();
    }

    public void register(Household h) {
        households.add(h);
        System.out.println("Household registered: " + h.getHouseholdId());
    }

    public Household find(String householdId) {
        for (Household h : households) {
            if (h.getHouseholdId().equalsIgnoreCase(householdId)) {
                return h;
            }
        }
        System.out.println("Household not found: " + householdId);
        return null;
    }

    public List<Household> listAll() {
        return households;
    }
}
