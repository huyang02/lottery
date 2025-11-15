package dao.impl;

import dao.RandomClientDao;
import pojo.randomclient;
import util.JDBCutil;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class RandomClientDaoImpl implements RandomClientDao {
    @Override
    public void save(randomclient client) {
        String sql = "INSERT INTO randomclient " +
                "(mobilePhone, username, priceLevel, item, department, company, createTime) " +
                "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (Connection conn = JDBCutil.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {

            ps.setString(1, client.getMobilePhone());
            ps.setString(2, client.getUsername());
            ps.setInt(3, client.getPriceLevel());
            ps.setString(4, client.getItem());
            ps.setString(5, client.getDepartment());
            ps.setString(6, client.getCompany());
            ps.setTimestamp(7, new java.sql.Timestamp(client.getCreateTime().getTime()));

            int rowsAffected = ps.executeUpdate();
            if (rowsAffected > 0) {
                System.out.println("Client saved successfully.");
            } else {
                System.out.println("Failed to save client.");
            }
        } catch (SQLException e) {
            System.err.println("Error saving client: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
