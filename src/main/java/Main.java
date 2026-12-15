import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final String DB_FILE = "db.txt";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Path dbPath = Paths.get(DB_FILE);

        while (true) {
            System.out.println("\n--- MENU ---");
            System.out.println("1. Usuń studenta");
            System.out.println("2. Zaktualizuj dane studenta");
            System.out.println("0. Wyjście");
            System.out.print("Wybierz opcję: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    deleteStudent(scanner, dbPath);
                    break;
                case "2":
                    updateStudentAge(scanner, dbPath);
                    break;
                case "0":
                    System.out.println("Zamykanie programu.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Nieprawidłowa opcja. Spróbuj ponownie.");
                    break;
            }
        }
    }

    private static void deleteStudent(Scanner scanner, Path dbPath) {
        System.out.print("Podaj imię i nazwisko studenta do usunięcia: ");
        String targetStudent = normalizeSpaces(scanner.nextLine());

        if (targetStudent.isEmpty()) {
            System.out.println("Nie podano imienia i nazwiska.");
            return;
        }

        try {
            ensureFileExists(dbPath);
            List<String> lines = Files.readAllLines(dbPath, StandardCharsets.UTF_8);
            List<String> remainingLines = new ArrayList<>();
            boolean removed = false;

            for (String line : lines) {
                String studentName = extractStudentName(line);
                if (!removed && studentName.equalsIgnoreCase(targetStudent)) {
                    removed = true;
                } else {
                    remainingLines.add(line);
                }
            }

            if (removed) {
                Files.write(dbPath, remainingLines, StandardCharsets.UTF_8);
                System.out.println("Usunięto studenta: " + targetStudent + " i zapisano plik " + DB_FILE + ".");
            } else {
                System.out.println("Nie znaleziono wpisu dla: " + targetStudent + ".");
            }
        } catch (IOException e) {
            System.out.println("Błąd podczas obsługi pliku " + DB_FILE + ": " + e.getMessage());
        }
    }

    private static void updateStudentAge(Scanner scanner, Path dbPath) {
        System.out.print("Podaj imię i nazwisko studenta: ");
        String targetStudent = normalizeSpaces(scanner.nextLine());

        if (targetStudent.isEmpty()) {
            System.out.println("Nie podano imienia i nazwiska.");
            return;
        }

        try {
            ensureFileExists(dbPath);
            List<String> lines = Files.readAllLines(dbPath, StandardCharsets.UTF_8);
            List<String> updatedLines = new ArrayList<>();
            boolean updated = false;

            for (String line : lines) {
                String studentName = extractStudentName(line);
                if (!updated && studentName.equalsIgnoreCase(targetStudent)) {
                    System.out.print("Podaj nowy wiek: ");
                    String ageInput = scanner.nextLine().trim();
                    int newAge;
                    try {
                        newAge = Integer.parseInt(ageInput);
                        if (newAge <= 0 || newAge > 120) {
                            System.out.println("Podaj poprawny wiek (1-120).");
                            return;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Wiek musi być liczbą całkowitą.");
                        return;
                    }

                    String canonicalName = studentName.isEmpty() ? targetStudent : studentName;
                    updatedLines.add(canonicalName + "; " + newAge);
                    updated = true;
                } else {
                    updatedLines.add(line);
                }
            }

            if (updated) {
                Files.write(dbPath, updatedLines, StandardCharsets.UTF_8);
                System.out.println("Zaktualizowano wiek studenta: " + targetStudent + " i zapisano " + DB_FILE + ".");
            } else {
                System.out.println("Nie znaleziono studenta: " + targetStudent + ".");
            }
        } catch (IOException e) {
            System.out.println("Błąd podczas obsługi pliku " + DB_FILE + ": " + e.getMessage());
        }
    }

    private static void ensureFileExists(Path dbPath) throws IOException {
        if (!Files.exists(dbPath)) {
            Files.createFile(dbPath);
        }
    }

    private static String extractStudentName(String line) {
        String trimmed = line.trim();
        if (trimmed.contains(";")) {
            return normalizeSpaces(trimmed.split(";", 2)[0]);
        }
        if (trimmed.contains(",")) {
            return normalizeSpaces(trimmed.split(",", 2)[0]);
        }
        return normalizeSpaces(trimmed);
    }

    private static String normalizeSpaces(String input) {
        return input == null ? "" : input.trim().replaceAll("\\s+", " ");
    }
}