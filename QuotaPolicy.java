import java.time.LocalDate;
import java.time.Month;

public class QuotaPolicy {

    public boolean withinQuota(String householdId, String category, int qty, LocalDate onDate, Household household) {
        switch (category.toLowerCase()) {
            case "blanket":
                return qty <= 2;
            case "hygiene kit":
                return qty <= 1;
            case "heater":

                Month m = onDate.getMonth();
                if (m.getValue() >= Month.OCTOBER.getValue() || m.getValue() <= Month.MARCH.getValue()) {
                    return qty <= 1;
                } else {
                    return false;
                }
            case "baby supply":

                if (household.hasInfant()) {
                    return qty <= 30;
                } else {
                    return false;
                }
            default:

                return true;
        }
    }
}
