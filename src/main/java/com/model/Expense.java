package com.model;
import java.time.LocalDate;

public class Expense {
    private int expenseId;
    private String categoryName;
    private double amount;
    private String payment;
    private LocalDate date;
    private String note;

    public Expense(){
        this.date = LocalDate.now();
    }

    public Expense(int expenseId, String categoryName, double amount, String payment, LocalDate date, String note) {
        this.expenseId = expenseId;
        this.categoryName = categoryName;
        this.amount = amount;
        this.date = date;
        this.payment = payment;
        this.note = note;
    }

    public Expense(String categoryName, double amount, String payment, String note) {
        this.categoryName = categoryName;
        this.amount = amount;
        this.payment = payment;
        this.note = note;
        this.date = LocalDate.now();
    }

    public Expense(String categoryName, double amount, String payment, LocalDate date, String note) {
        this.categoryName = categoryName;
        this.amount = amount;
        this.payment = payment;
        this.date = date;
        this.note = note;
    }

    public int getExpenseId() {
        return expenseId;
    }

    public void setExpenseId(int expenseId) {
        this.expenseId = expenseId;
    }

    public String getCategoryName() {
        return categoryName;
    }

    public void setCategoryName(String categoryName) {
        this.categoryName = categoryName;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getPayment() {
        return payment;
    }

    public void setPayment(String payment) {
        this.payment = payment;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public String getNote() {
        return note;
    }

    public void setNote(String note) {
        this.note = note;
    }
}