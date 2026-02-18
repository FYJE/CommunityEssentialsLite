import java.time.LocalDate;

public class Household {
    private String householdId;
    private int membersCount;
    private boolean hasInfant;
    private boolean hasElderly;
    private boolean hasMedical;
    private LocalDate registeredDate;

    public Household(String householdId, int membersCount, boolean hasInfant, boolean hasElderly, boolean hasMedical) {
        this.householdId = householdId;
        this.membersCount = membersCount;
        this.hasInfant = hasInfant;
        this.hasElderly = hasElderly;
        this.hasMedical = hasMedical;
        this.registeredDate = LocalDate.now();
    }

    public String getHouseholdId() {
        return householdId;
    }

    public int getMembersCount() {
        return membersCount;
    }

    public boolean hasInfant() {
        return hasInfant;
    }

    public boolean hasElderly() {
        return hasElderly;
    }

    public boolean hasMedical() {
        return hasMedical;
    }

    public LocalDate getRegisteredDate() {
        return registeredDate;
    }

    @Override
    public String toString() {
        return "Household ID: " + householdId +
               "\nMembers: " + membersCount +
               "\nInfant: " + hasInfant +
               "\nElderly: " + hasElderly +
               "\nMedical: " + hasMedical +
               "\nRegistered: " + registeredDate;
    }
}
