package com.bank.service;

import com.bank.dao.AccountDao;
import com.bank.dao.AccountDaoImpl;
import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.SavingsAccount;
import com.bank.model.Account;
import com.bank.exception.AccountNotFoundException;
import com.bank.exception.InsufficientBalanceException;


public class BankServiceImpl implements BankService {

    private AccountDao accountDao = new AccountDaoImpl();

    @Override
    public void createSavingsAccount(int accountNumber, String name, double initialBalance) {
        Account account = new SavingsAccount(accountNumber, name, initialBalance);
        accountDao.createAccount(account);
    }

    @Override
    public void createCurrentAccount(int accountNumber, String name, double initialBalance) {
        Account account = new CurrentAccount(accountNumber, name, initialBalance);
        accountDao.createAccount(account);
    }

    // ABHI YE SAB NEXT STEPS ME AAYENGE
    @Override
    public void deposit(int accountNumber, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit amount must be positive");
        }

        Account account = accountDao.getAccountByNumber(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException("Account not found: " + accountNumber);
        }

        double newBalance = account.getBalance() + amount;

        accountDao.updateBalance(accountNumber, newBalance);

        System.out.println("Amount deposited successfully. New Balance: " + newBalance);
    }


    @Override
    public void withdraw(int accountNumber, double amount) {

        if (amount <= 0) {
            throw new IllegalArgumentException("Withdraw amount must be positive");
        }

        Account account = accountDao.getAccountByNumber(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException("Account not found: " + accountNumber);
        }

        double currentBalance = account.getBalance();

        // Savings account rule
        if (account instanceof SavingsAccount) {
            if (currentBalance - amount < 1000) {
                throw new InsufficientBalanceException(
                        "Minimum balance of 1000 must be maintained");
            }
        } else {
            // Current account rule
            if (amount > currentBalance) {
                throw new InsufficientBalanceException("Insufficient balance");
            }
        }

        double newBalance = currentBalance - amount;
        accountDao.updateBalance(accountNumber, newBalance);

        System.out.println("Withdrawal successful. New Balance: " + newBalance);
    }


    @Override
    public double checkBalance(int accountNumber) {

        Account account = accountDao.getAccountByNumber(accountNumber);

        if (account == null) {
            throw new AccountNotFoundException("Account not found: " + accountNumber);
        }

        return account.getBalance();
    }


    @Override
    public void showTransactionHistory(int accountNumber) {
        throw new UnsupportedOperationException("Not implemented yet");
    }
}
