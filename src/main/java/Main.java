import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "db.txt";

    public static void main(String[] args) {
        List<Student> students = loadFromFile();
        Scanner scanner = new Scanner(System.in);

        System.out.print("Podaj imię: ");
        String firstName = scanner.nextLine().trim();

        System.out.print("Podaj nazwisko: ");
        String lastName = scanner.nextLine().trim();

        System.out.print("Podaj wiek: ");
        int age = Integer.parseInt(scanner.nextLine().trim());

        System.out.print("Podaj datę urodzenia: ");
        String birthDate = scanner.nextLine().trim();

        Student student = new Student(firstName, lastName, age, birthDate);
        students.add(student);
        saveToFile(students);

        System.out.println("Zapisano: " + student);
        scanner.close();
    }

    private static List<Student> loadFromFile() {
        List<Student> list = new ArrayList<>();
        File file = new File(FILE_NAME);
        if (!file.exists()) {
            return list;
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                if (!line.isBlank()) {
                    list.add(Student.Parse(line));
                }
            }
        } catch (IOException | NumberFormatException e) {
            System.out.println("Błąd odczytu pliku: " + e.getMessage());
        }
        return list;
    }

    private static void saveToFile(List<Student> students) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(FILE_NAME, false))) {
            for (Student s : students) {
                writer.write(s.toFileString());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Błąd zapisu pliku: " + e.getMessage());
        }
    }
}