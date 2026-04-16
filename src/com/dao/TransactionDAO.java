package com.dao;

import com.bank.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class TransactionDAO {

    // 🧾 Only INSERT transaction (no history retrieval)
    public void addTransaction(int userId, String type, double amount) throws Exception {

        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "INSERT INTO transactions(user_id, type, amount) VALUES (?, ?, ?)"
        );

        ps.setInt(1, userId);
        ps.setString(2, type);
        ps.setDouble(3, amount);

        ps.executeUpdate();
    }
}