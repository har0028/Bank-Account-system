package com.bank.model;

import java.util.ArrayList;
import java.util.List;

public abstract class Account {

    private int accountNumber;
    private String accountHolderName;
    protected double balance;

    // Transaction history
    private List<String> transactions = new ArrayList<>();

    public Account(int accountNumber, String accountHolderName, double balance) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = balance;
    }

    public int getAccountNumber() {
        return accountNumber;
    }

    public String getAccountHolderName() {
        return accountHolderName;
    }

    public double getBalance() {
        return balance;
    }

    // Common deposit logic
    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            addTransaction("Deposited: " + amount);
        }
    }

    // Add transaction entry
    protected void addTransaction(String message) {
        transactions.add(message);
    }

    // Get all transactions
    public List<String> getTransactions() {
        return transactions;
    }

    // Withdraw logic will differ for account types
    public abstract void withdraw(double amount);
}
