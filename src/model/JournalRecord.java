package model;

import java.time.LocalDate;

public class JournalRecord {

    private String lastName;
    private String firstName;
    private LocalDate birthDate;
    private String phone;
    private Address address;

    public JournalRecord(String lastName,
                         String firstName,
                         LocalDate birthDate,
                         String phone,
                         Address address) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.birthDate = birthDate;
        this.phone = phone;
        this.address = address;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getPhone() {
        return phone;
    }

    public Address getAddress() {
        return address;
    }

    @Override
    public String toString() {
        return lastName + " " + firstName +
                ", дата народження: " + birthDate +
                ", телефон: " + phone +
                ", адреса: " + address;
    }
}
