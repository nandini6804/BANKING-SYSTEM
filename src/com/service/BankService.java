package com.service;

import com.dao.UserDAO;
import com.dao.TransactionDAO;
import com.model.user;
import com.exception.InsufficientBalanceException;

public class BankService {

    UserDAO dao = new UserDAO();
    TransactionDAO tdao = new TransactionDAO();

    // 💰 Deposit (with transaction logging)
    public void deposit(int userId, double amount) throws Exception {

        user user = dao.getUser(userId);

        if (user == null) {
            throw new Exception("User not found");
        }

        double newBalance = user.getBalance() + amount;

        dao.updateBalance(userId, newBalance);

        // ✅ Save transaction
        tdao.addTransaction(userId, "DEPOSIT", amount);

        System.out.println(" Your Deposit Amount Successfully Added");
    }

    // 💸 Withdraw (with transaction logging)
    public void withdraw(int userId, double amount) throws Exception {

        user user = dao.getUser(userId);

        if (user == null) {
            throw new Exception(" Sorry This User is not found");
        }

        if (user.getBalance() < amount) {
            throw new InsufficientBalanceException("Low Balance");
        }

        double newBalance = user.getBalance() - amount;

        dao.updateBalance(userId, newBalance);

        // ✅ Save transaction
        tdao.addTransaction(userId, "WITHDRAW", amount);

        System.out.println(" Congrats.....Withdrawal Successful ");
    }
    public void transfer(int fromId, int toId, double amount) throws Exception {

        java.sql.Connection con = null;

        try {
            con = com.bank.util.DBConnection.getConnection();

            // 🔥 Start transaction
            con.setAutoCommit(false);

            user fromUser = dao.getUser(fromId);
            user toUser = dao.getUser(toId);

            if (fromUser == null || toUser == null) {
                throw new Exception("User not found");
            }

            if (fromUser.getBalance() < amount) {
                throw new InsufficientBalanceException("Low Balance");
            }

            // 💸 Deduct from sender
            double fromNewBalance = fromUser.getBalance() - amount;
            dao.updateBalance(fromId, fromNewBalance);

            // 💰 Add to receiver
            double toNewBalance = toUser.getBalance() + amount;
            dao.updateBalance(toId, toNewBalance);

            // 🧾 Store transaction (optional but recommended)
            tdao.addTransaction(fromId, "TRANSFER_OUT", amount);
            tdao.addTransaction(toId, "TRANSFER_IN", amount);

            // ✅ SUCCESS
            con.commit();
            System.out.println(" Congrats Amount is Transfered Successfully ");

        } catch (Exception e) {

            if (con != null) {
                con.rollback(); // ❌ Undo everything
            }

            System.out.println("Sorry your Transaction is failed");
            throw e;

        } finally {
            if (con != null) {
                con.setAutoCommit(true);
            }
        }
    }
 // Inside BankService class
    public user login(String username, String password) throws Exception {
        user user = dao.login(username, password);  // calls UserDAO
        if (user == null) {
            throw new Exception("Invalid username or password");
        }
        return user;
    }
}