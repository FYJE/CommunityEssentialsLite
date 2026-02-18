import java.time.LocalDate;

public class HouseholdHead extends Person {
    private String nationalId;
    private String gender;
    private LocalDate dateOfBirth;
    private String occupation;

    public HouseholdHead(String personId, String fullName, String phone,
                         String nationalId, String gender, LocalDate dateOfBirth, String occupation) {
        super(personId, fullName, phone);
        this.nationalId = nationalId;
        this.gender = gender;
        this.dateOfBirth = dateOfBirth;
        this.occupation = occupation;
    }

    public String getNationalId() {
        return nationalId;
    }

    public String getGender() {
        return gender;
    }

    public LocalDate getDateOfBirth() {
        return dateOfBirth;
    }

    public String getOccupation() {
        return occupation;
    }

    @Override
    public String toString() {
        return super.toString() +
               "\nNational ID: " + nationalId +
               "\nGender: " + gender +
               "\nDate of Birth: " + dateOfBirth +
               "\nOccupation: " + occupation;
    }
}
