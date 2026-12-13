import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      Scanner scanner = new Scanner(System.in);

      while (true) {
        System.out.println("\n1 - Dodaj studenta");
        System.out.println("2 - Wypisz wszystkich studentów");
        System.out.println("0 - Wyjdź");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
          System.out.print("Podaj imię: ");
          String name = scanner.nextLine();

          System.out.print("Podaj nazwisko: ");
          String surname = scanner.nextLine();

          System.out.print("Podaj wiek: ");
          int age = scanner.nextInt();
          scanner.nextLine();

          s.addStudent(new Student(name, surname, age));
        } else if (choice == 2) {
          var students = s.getStudents();
          for (Student current : students) {
            System.out.println(current.ToString());
          }
        } else if (choice == 0) {
          break;
        }
      }

      scanner.close();
    } catch (IOException e) {
      System.out.println("Błąd operacji na pliku.");
    }
  }
}