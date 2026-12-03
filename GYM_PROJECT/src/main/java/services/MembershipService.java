package services;

import database.DatabaseConnection;
import models.Membership;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class MembershipService {

    public boolean issueMembership(int memberId, int planId, String startDate, String endDate,
                                   double amountPaid, String paymentDate) {
        String sql = "INSERT INTO memberships (member_id, plan_id, start_date, end_date, amount_paid, payment_date, status) " +
                "VALUES (?,?,?,?,?,?,'Active')";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, memberId);
            pstmt.setInt(2, planId);
            pstmt.setString(3, startDate);
            pstmt.setString(4, endDate);
            pstmt.setDouble(5, amountPaid);
            pstmt.setString(6, paymentDate);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public List<Membership> getAllMemberships() {
        List<Membership> list = new ArrayList<>();
        String sql = "SELECT ms.*, m.name AS member_name, p.name AS plan_name " +
                "FROM memberships ms " +
                "JOIN members m ON ms.member_id = m.member_id " +
                "JOIN plans p ON ms.plan_id = p.plan_id " +
                "ORDER BY ms.membership_id DESC";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                list.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    public int getActiveMembershipsCount() {
        String sql = "SELECT COUNT(*) FROM memberships WHERE status = 'Active'";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    public double getTotalRevenue() {
        String sql = "SELECT SUM(amount_paid) FROM memberships";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    public int getExpiringSoonCount() {
        // Members whose membership ends within the next 7 days
        String sql = "SELECT COUNT(*) FROM memberships WHERE status='Active' " +
                "AND date(end_date) BETWEEN date('now') AND date('now', '+7 days')";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Membership mapRow(ResultSet rs) throws SQLException {
        return new Membership(
                rs.getInt("membership_id"),
                rs.getInt("member_id"),
                rs.getInt("plan_id"),
                rs.getString("member_name"),
                rs.getString("plan_name"),
                rs.getString("start_date"),
                rs.getString("end_date"),
                rs.getDouble("amount_paid"),
                rs.getString("payment_date"),
                rs.getString("status")
        );
    }
}
