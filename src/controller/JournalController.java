package controller;

import model.Address;
import model.JournalRecord;
import storage.JsonStorage;
import view.ConsoleView;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.List;

public class JournalController {

    private final ConsoleView view;
    private final JsonStorage storage;

    public JournalController(ConsoleView view, JsonStorage storage) {
        this.view = view;
        this.storage = storage;
    }

    public void run() {
        view.showMessage("Введення запису в журнал куратора");

        JournalRecord record = createRecord();
        storage.addRecord(record);

        view.showMessage("Запис успішно додано.");
        view.showRecords(storage.getAllRecords());
    }

    private JournalRecord createRecord() {
        String lastName = askNonEmpty("Введіть прізвище");
        String firstName = askNonEmpty("Введіть ім'я");
        LocalDate birthDate = askBirthDate();
        String phone = askPhone();
        Address address = askAddress();

        return new JournalRecord(
                lastName,
                firstName,
                birthDate,
                phone,
                address
        );
    }

    // ===== validation helpers =====

    private String askNonEmpty(String message) {
        while (true) {
            String value = view.ask(message);
            if (!value.trim().isEmpty()) {
                return value;
            }
            view.showMessage("Поле не може бути порожнім. Спробуйте ще раз.");
        }
    }

    private LocalDate askBirthDate() {
        while (true) {
            String input = view.ask("Введіть дату народження (YYYY-MM-DD)");
            try {
                return LocalDate.parse(input);
            } catch (DateTimeParseException e) {
                view.showMessage("Невірний формат дати. Спробуйте ще раз.");
            }
        }
    }

    private String askPhone() {
        while (true) {
            String phone = view.ask("Введіть номер телефону");
            if (phone.matches("\\+?\\d{10,13}")) {
                return phone;
            }
            view.showMessage("Невірний формат телефону. Спробуйте ще раз.");
        }
    }

    private Address askAddress() {
        view.showMessage("Введіть домашню адресу");

        String street = askNonEmpty("Вулиця");
        String house = askNonEmpty("Будинок");
        String apartment = askNonEmpty("Квартира");

        return new Address(street, house, apartment);
    }
}
