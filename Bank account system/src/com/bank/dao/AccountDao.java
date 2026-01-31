package com.bank.dao;

import com.bank.model.Account;
import java.util.List;
//DAO - data acess object
public interface AccountDao {

    void createAccount(Account account);

    Account getAccountByNumber(int accountNumber);

    void updateBalance(int accountNumber, double newBalance);

    void saveTransaction(int accountNumber, String type, double amount, double balanceAfter);


    // ---------------- SHOW TRANSACTION HISTORY ----------------
    void showTransactions(int accountNumber);

    List<Account> getAllAccounts();
}
