
package hospital;

public class Patient {

    private int patientId;
    private String name;
    private int age;
    private String gender;
    private String phone;

    public Patient(int patientId, String name, int age,
                   String gender, String phone) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.phone = phone;
    }

    public int getPatientId() {
        return patientId;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public String getGender() {
        return gender;
    }

    public String getPhone() {
        return phone;
    }

    public boolean isValid() {

        return patientId > 0
                && name != null && !name.trim().isEmpty()
                && age > 0 && age <= 120
                && gender != null
                && (gender.equalsIgnoreCase("Male")
                    || gender.equalsIgnoreCase("Female")
                    || gender.equalsIgnoreCase("Other"))
                && phone != null
                && phone.matches("[0-9]{10}");
    }
}
