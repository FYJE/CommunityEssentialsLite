public abstract class Person {
    protected String personId;
    protected String fullName;
    protected String phone;

    public Person(String personId, String fullName, String phone) {
        this.personId = personId;
        this.fullName = fullName;
        this.phone = phone;
    }

    public String getPersonId() {
        return personId;
    }

    public String getFullName() {
        return fullName;
    }

    public String getPhone() {
        return phone;
    }

    @Override
    public String toString() {
        return "ID: " + personId + "\nName: " + fullName + "\nPhone: " + phone;
    }
}
