package org.example;

import java.util.ArrayList;
import java.util.List;

public class Garage {
    private Integer number;
    private String ownerName;
    private List<String> phones = new ArrayList<>();
    private String address;
    private String status; // "ACTIVE", "SOLD", "RENTED"
    private double debt;
    private List<Payment> payments = new ArrayList<>();

    public Garage() {
        this.status = "ACTIVE";
    }

    // Геттеры и сеттеры
    public Integer getNumber() { return number; }
    public void setNumber(Integer number) { this.number = number; }

    public String getOwnerName() { return ownerName; }
    public void setOwnerName(String ownerName) { this.ownerName = ownerName; }

    public List<String> getPhones() { return phones; }
    public void setPhones(List<String> phones) {
        this.phones = phones != null ? phones : new ArrayList<>();
    }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public double getDebt() { return debt; }
    public void setDebt(double debt) { this.debt = debt; }

    public List<Payment> getPayments() { return payments; }
    public void setPayments(List<Payment> payments) {
        this.payments = payments != null ? payments : new ArrayList<>();
    }

    public String getPhonesAsString() {
        return String.join(", ", phones);
    }

    public void addPayment(Payment payment) {
        this.payments.add(0, payment); // новые сверху
        this.debt = Math.max(0, this.debt - payment.getAmount());
    }
}