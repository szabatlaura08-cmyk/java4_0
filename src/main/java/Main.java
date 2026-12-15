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
            System.out.println("0. Wyjście");
            System.out.print("Wybierz opcję: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    deleteStudent(scanner, dbPath);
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
        String targetStudent = scanner.nextLine().trim().replaceAll("\\s+", " ");

        if (targetStudent.isEmpty()) {
            System.out.println("Nie podano imienia i nazwiska.");
            return;
        }

        try {
            if (!Files.exists(dbPath)) {
                Files.createFile(dbPath);
            }

            List<String> lines = Files.readAllLines(dbPath, StandardCharsets.UTF_8);
            List<String> remainingLines = new ArrayList<>();
            boolean removed = false;

            for (String line : lines) {
                String normalizedLine = line.trim().replaceAll("\\s+", " ");
                if (!removed && normalizedLine.equalsIgnoreCase(targetStudent)) {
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
}