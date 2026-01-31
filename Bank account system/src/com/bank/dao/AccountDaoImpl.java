package com.bank.dao;

import com.bank.model.Account;
import com.bank.model.CurrentAccount;
import com.bank.model.SavingsAccount;
import com.bank.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

public class AccountDaoImpl implements AccountDao {

    // ---------------- CREATE ACCOUNT ----------------
    @Override
    public void createAccount(Account account) {

        String sql = "INSERT INTO accounts (account_number, name, balance, account_type) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, account.getAccountNumber());
            ps.setString(2, account.getAccountHolderName());
            ps.setDouble(3, account.getBalance());
            ps.setString(4, account.getClass().getSimpleName().toUpperCase());

            ps.executeUpdate();
            System.out.println("Account saved to database successfully");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- GET ACCOUNT BY NUMBER ----------------
    @Override
    public Account getAccountByNumber(int accountNumber) {

        String sql = "SELECT * FROM accounts WHERE account_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);
            ResultSet rs = ps.executeQuery();

            if (rs.next()) {

                String name = rs.getString("name");
                double balance = rs.getDouble("balance");
                String type = rs.getString("account_type");

                if (type.equalsIgnoreCase("SAVINGS")) {
                    return new SavingsAccount(accountNumber, name, balance);
                } else {
                    return new CurrentAccount(accountNumber, name, balance);
                }
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // ---------------- UPDATE BALANCE ----------------
    @Override
    public void updateBalance(int accountNumber, double newBalance) {

        String sql = "UPDATE accounts SET balance = ? WHERE account_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setDouble(1, newBalance);
            ps.setInt(2, accountNumber);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- SAVE TRANSACTION ----------------
    @Override
    public void saveTransaction(int accountNumber, String type, double amount, double balanceAfter) {

        String sql = "INSERT INTO transactions (account_number, type, amount, balance_after) VALUES (?, ?, ?, ?)";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);
            ps.setString(2, type);
            ps.setDouble(3, amount);
            ps.setDouble(4, balanceAfter);
            ps.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- SHOW TRANSACTION HISTORY ----------------
    @Override
    public void showTransactions(int accountNumber) {

        String sql = "SELECT * FROM transactions WHERE account_number = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setInt(1, accountNumber);
            ResultSet rs = ps.executeQuery();

            boolean found = false;

            while (rs.next()) {
                found = true;
                System.out.println(
                        rs.getTimestamp("transaction_time") + " | " +
                                rs.getString("type") + " | Amount: " +
                                rs.getDouble("amount") + " | Balance: " +
                                rs.getDouble("balance_after")
                );
            }

            if (!found) {
                System.out.println("No transactions found.");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // ---------------- GET ALL ACCOUNTS (OPTIONAL / NOT USED NOW) ----------------
    @Override
    public List<Account> getAllAccounts() {
        return null;
    }
}
