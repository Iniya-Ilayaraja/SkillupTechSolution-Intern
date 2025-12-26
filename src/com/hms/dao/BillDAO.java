package com.hms.dao;
import com.hms.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class BillDAO {
	public void generateBill(int pid, double amount, String desc) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO bill(patient_id, amount, description) VALUES (?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, pid);
            ps.setDouble(2, amount);
            ps.setString(3, desc);
            ps.executeUpdate();
            System.out.println("Bill Generated");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
