package org.example;

import java.time.LocalDate;

public class Payment {
    private LocalDate date;
    private double amount;
    private String period;
    private String type;
    private String comment;

    public Payment() {}

    public Payment(double amount, String period, String type) {
        this.date = LocalDate.now();
        this.amount = amount;
        this.period = period;
        this.type = type;
    }

    // Геттеры и сеттеры
    public LocalDate getDate() { return date; }
    public void setDate(LocalDate date) { this.date = date; }

    public double getAmount() { return amount; }
    public void setAmount(double amount) { this.amount = amount; }

    public String getPeriod() { return period; }
    public void setPeriod(String period) { this.period = period; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getComment() { return comment; }
    public void setComment(String comment) { this.comment = comment; }
}