public class Student {
    private String firstName;
    private String lastName;
    private int age;
    private String birthDate;

    public Student(String firstName, String lastName, int age, String birthDate) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.birthDate = birthDate;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(String birthDate) {
        this.birthDate = birthDate;
    }

    public String toFileString() {
        return firstName + "-" + lastName + "-" + age + "-" + birthDate;
    }

    public static Student Parse(String line) {
        String[] parts = line.split(";");
        String firstName = parts.length > 0 ? parts[0].trim() : "";
        String lastName = parts.length > 1 ? parts[1].trim() : "";
        int age = parts.length > 2 ? Integer.parseInt(parts[2].trim()) : 0;
        String birthDate = parts.length > 3 ? parts[3].trim() : "";
        return new Student(firstName, lastName, age, birthDate);
    }

    @Override
    public String toString() {
        return firstName + " " + lastName + ", wiek: " + age + ", data urodzenia: " + birthDate;
    }
}