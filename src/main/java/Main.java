import java.io.IOException;
import java.util.Scanner;

class Main {
  public static void main(String[] args) {
    try {
      Service s = new Service();
      Scanner scanner = new Scanner(System.in);

      while (true) {
        System.out.println("\n1 - Dodaj studenta\n2 - Wypisz studentów\n0 - Wyjdź");
        int choice = scanner.nextInt();
        scanner.nextLine();

        if (choice == 1) {
          System.out.print("Podaj imię: ");
          String name = scanner.nextLine();
          System.out.print("Podaj wiek: ");
          int age = scanner.nextInt();
          scanner.nextLine();
          s.addStudent(new Student(name, age));
        } else if (choice == 2) {
          for (Student current : s.getStudents()) {
            System.out.println(current.ToString());
          }
        } else if (choice == 0) {
          break;
        }
      }
      scanner.close();
    } catch (IOException e) {
      System.out.println("Błąd pliku.");
    }
  }
}