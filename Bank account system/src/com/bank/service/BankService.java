package com.bank.service;

public interface BankService {

    void createSavingsAccount(int accountNumber, String name, double initialBalance);

    void createCurrentAccount(int accountNumber, String name, double initialBalance);

    void deposit(int accountNumber, double amount);

    void withdraw(int accountNumber, double amount);

    double checkBalance(int accountNumber);

    void showTransactionHistory(int accountNumber);
}
