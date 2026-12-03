package services;

import database.DatabaseConnection;
import models.Plan;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class PlanService {

    public List<Plan> getAllPlans() {
        List<Plan> plans = new ArrayList<>();
        String sql = "SELECT * FROM plans ORDER BY price";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                plans.add(mapRow(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return plans;
    }

    public boolean addPlan(Plan plan) {
        String sql = "INSERT INTO plans (name, duration_months, price, description) VALUES (?,?,?,?)";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, plan.getName());
            pstmt.setInt(2, plan.getDurationMonths());
            pstmt.setDouble(3, plan.getPrice());
            pstmt.setString(4, plan.getDescription());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updatePlan(Plan plan) {
        String sql = "UPDATE plans SET name=?, duration_months=?, price=?, description=? WHERE plan_id=?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setString(1, plan.getName());
            pstmt.setInt(2, plan.getDurationMonths());
            pstmt.setDouble(3, plan.getPrice());
            pstmt.setString(4, plan.getDescription());
            pstmt.setInt(5, plan.getPlanId());
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean deletePlan(int planId) {
        String sql = "DELETE FROM plans WHERE plan_id = ?";
        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement pstmt = conn.prepareStatement(sql)) {
            pstmt.setInt(1, planId);
            return pstmt.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public int getTotalPlans() {
        String sql = "SELECT COUNT(*) FROM plans";
        try (Connection conn = DatabaseConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    private Plan mapRow(ResultSet rs) throws SQLException {
        return new Plan(
                rs.getInt("plan_id"),
                rs.getString("name"),
                rs.getInt("duration_months"),
                rs.getDouble("price"),
                rs.getString("description")
        );
    }
}
