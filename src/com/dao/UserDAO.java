package com.dao;

import com.model.user;
import com.bank.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class UserDAO {

    public user getUser(int id) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM users WHERE id=?"
        );
        ps.setInt(1, id);

        ResultSet rs = ps.executeQuery();

        if (rs.next()) {
            user u = new user();   
            u.setId(rs.getInt("id"));
            u.setBalance(rs.getDouble("balance"));
            return u;
        }
        return null;
    }

    public void updateBalance(int id, double balance) throws SQLException {
        Connection con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement(
            "UPDATE users SET balance=? WHERE id=?"
        );
        ps.setDouble(1, balance);
        ps.setInt(2, id);

        ps.executeUpdate();
    }
    public user login(String username, String password) throws Exception {
        Connection con = DBConnection.getConnection();
        PreparedStatement ps = con.prepareStatement(
            "SELECT * FROM users WHERE username=? AND password=?"
        );
        ps.setString(1, username);
        ps.setString(2, password);

        ResultSet rs = ps.executeQuery();
        if (rs.next()) {
            user u = new user();
            u.setId(rs.getInt("id"));
            u.setName(rs.getString("name"));
            u.setBalance(rs.getDouble("balance"));
            return u;
        }
        return null;
    }
}