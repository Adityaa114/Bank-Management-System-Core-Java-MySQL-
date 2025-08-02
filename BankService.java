import java.sql.*;
import java.util.*;
import java.io.*;

public class BankService {
    private Connection conn;

    public BankService() {
        try {
            Properties props = new Properties();
            props.load(new FileInputStream("db.properties"));
            String url = props.getProperty("url");
            String user = props.getProperty("username");
            String pass = props.getProperty("password");

            conn = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public boolean createAccount(String accNo, String name) {
        String sql = "INSERT INTO accounts (account_number, holder_name, balance) VALUES (?, ?, 0)";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, accNo);
            stmt.setString(2, name);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            System.out.println("Error: Account may already exist.");
        }
        return false;
    }

    public boolean deposit(String accNo, double amount) {
        String sql = "UPDATE accounts SET balance = balance + ? WHERE account_number = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setDouble(1, amount);
            stmt.setString(2, accNo);
            return stmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public boolean withdraw(String accNo, double amount) {
        try {
            conn.setAutoCommit(false);

            PreparedStatement check = conn.prepareStatement("SELECT balance FROM accounts WHERE account_number = ?");
            check.setString(1, accNo);
            ResultSet rs = check.executeQuery();

            if (rs.next()) {
                double balance = rs.getDouble("balance");
                if (balance >= amount) {
                    PreparedStatement withdraw = conn.prepareStatement(
                        "UPDATE accounts SET balance = balance - ? WHERE account_number = ?");
                    withdraw.setDouble(1, amount);
                    withdraw.setString(2, accNo);
                    withdraw.executeUpdate();
                    conn.commit();
                    return true;
                }
            }

            conn.rollback();
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return false;
    }

    public BankAccount getAccount(String accNo) {
        String sql = "SELECT * FROM accounts WHERE account_number = ?";
        try (PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, accNo);
            ResultSet rs = stmt.executeQuery();
            if (rs.next()) {
                return new BankAccount(
                    rs.getString("account_number"),
                    rs.getString("holder_name"),
                    rs.getDouble("balance")
                );
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public void showAllAccounts() {
        String sql = "SELECT * FROM accounts";
        try (Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                System.out.println("Account: " + rs.getString("account_number"));
                System.out.println("Holder: " + rs.getString("holder_name"));
                System.out.println("Balance: ₹" + rs.getDouble("balance"));
                System.out.println("-------------------------");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}