package com.elms.dao;

import com.elms.model.Leave;
import com.elms.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class LeaveDAO {

    // 1. Add a new leave request
	public boolean addLeave(Leave leave) {
	    String sql = "INSERT INTO leaves (employee_id, start_date, end_date, reason, status) VALUES (?, ?, ?, ?, ?)";

	    try (Connection conn = DBConnection.getConnection();
	         PreparedStatement pstmt = conn.prepareStatement(sql)) {

	        pstmt.setInt(1, leave.getEmployeeId());
	        pstmt.setDate(2, leave.getStartDate());
	        pstmt.setDate(3, leave.getEndDate());
	        pstmt.setString(4, leave.getReason());
	        pstmt.setString(5, leave.getStatus());

	        int rowsInserted = pstmt.executeUpdate();
	        return rowsInserted > 0;

	    } catch (SQLException e) {
	        e.printStackTrace();
	        return false;
	    }
	}


    // 2. Get all leaves
    public List<Leave> getAllLeaves() {
        List<Leave> leaveList = new ArrayList<>();
        String sql = "SELECT * FROM leaves";

        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {

            while (rs.next()) {
                Leave leave = new Leave();

                leave.setLeaveId(rs.getInt("leave_id"));
                leave.setEmployeeId(rs.getInt("employee_id"));
                leave.setStartDate(rs.getDate("start_date"));
                leave.setEndDate(rs.getDate("end_date"));
                leave.setReason(rs.getString("reason"));
                leave.setStatus(rs.getString("status"));

                leaveList.add(leave);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return leaveList;
    }
    
    // 3. Update Leave Status
    public boolean updateLeaveStatus(int leaveId, String status) {
        String sql = "UPDATE leaves SET status = ? WHERE leave_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, status);
            ps.setInt(2, leaveId);

            int rowsUpdated = ps.executeUpdate();
            return rowsUpdated > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }
    
    // 4. Get leaves by employeeId
    public List<Leave> getLeavesByEmployeeId(int employeeId) {
        List<Leave> leaveList = new ArrayList<>();
        String sql = "SELECT * FROM leaves WHERE employee_id = ?";

        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, employeeId);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                Leave leave = new Leave();
                leave.setLeaveId(rs.getInt("leave_id"));
                leave.setEmployeeId(rs.getInt("employee_id"));
                leave.setStartDate(rs.getDate("start_date"));
                leave.setEndDate(rs.getDate("end_date"));
                leave.setReason(rs.getString("reason"));
                leave.setStatus(rs.getString("status"));
                leaveList.add(leave);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        return leaveList;
    }

    
 // Delete a leave request by Leave ID
    public boolean deleteLeave(int leaveId) {
        String query = "DELETE FROM leaves WHERE leave_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(query)) {

            ps.setInt(1, leaveId);
            int rowsAffected = ps.executeUpdate();
            return rowsAffected > 0;

        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }


}
