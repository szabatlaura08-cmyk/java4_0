import java.io.IOException;
import java.util.Scanner;

public class Main {
  public static void main(String[] args) throws IOException {
    Service service = new Service();
    Scanner scanner = new Scanner(System.in);

    System.out.print("Podaj imię: ");
    String firstName = scanner.nextLine().trim();

    System.out.print("Podaj nazwisko: ");
    String lastName = scanner.nextLine().trim();

    System.out.print("Podaj wiek: ");
    int age = Integer.parseInt(scanner.nextLine().trim());

    System.out.print("Podaj datę urodzenia: ");
    String birthDate = scanner.nextLine().trim();

    service.addStudent(new Student(firstName, lastName, age, birthDate));

    System.out.print("Wpisz imię lub imię i nazwisko do wyszukania: ");
    String query = scanner.nextLine().trim();

    Student found = service.findStudentByName(query);
    if (found != null) {
      System.out.println("Znaleziono: " + found);
    } else {
      System.out.println("Nie znaleziono studenta.");
    }

    scanner.close();
  }
}