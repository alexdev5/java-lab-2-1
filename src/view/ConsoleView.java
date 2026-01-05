package view;

import model.JournalRecord;

import java.util.List;
import java.util.Scanner;

public class ConsoleView {

    private final Scanner scanner = new Scanner(System.in);

    public String ask(String message) {
        System.out.print(message + ": ");
        return scanner.nextLine();
    }

    public void showMessage(String message) {
        System.out.println(message);
    }

    public void showRecords(List<JournalRecord> records) {
        if (records.isEmpty()) {
            System.out.println("Журнал порожній.");
            return;
        }

        System.out.println("\n=== Записи журналу куратора ===");
        for (int i = 0; i < records.size(); i++) {
            System.out.println((i + 1) + ". " + records.get(i));
        }
    }
}
