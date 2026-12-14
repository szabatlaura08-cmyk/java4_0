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

  public static Student Parse(String line) {
    String clean = line.trim();
    String[] parts;

    if (clean.contains(";")) {
      parts = clean.split(";");
    } else {
      parts = clean.split("\\s+");
    }

    String firstName = parts.length > 0 ? parts[0].trim() : "";
    String lastName = parts.length > 1 ? parts[1].trim() : "";
    int age = 0;
    String birthDate = "";

    for (int i = 2; i < parts.length; i++) {
      String token = parts[i].trim();
      if (token.matches("\\d+") && age == 0) {
        age = Integer.parseInt(token);
      } else if (!token.isEmpty()) {
        birthDate = birthDate.isEmpty() ? token : birthDate + " " + token;
      }
    }

    return new Student(firstName, lastName, age, birthDate);
  }

  @Override
  public String toString() {
    return firstName + " " + lastName + " " + age + " " + birthDate;
  }
}