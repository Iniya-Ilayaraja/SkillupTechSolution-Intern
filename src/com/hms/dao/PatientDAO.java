package com.hms.dao;
import com.hms.model.Patient;
import com.hms.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class PatientDAO {
	 public void addPatient(Patient p) {
	        try {
	            Connection con = DBConnection.getConnection();
	            String sql = "INSERT INTO patient(name, age, gender, phone) VALUES (?,?,?,?)";
	            PreparedStatement ps = con.prepareStatement(sql);
	            ps.setString(1, p.getName());
	            ps.setInt(2, p.getAge());
	            ps.setString(3, p.getGender());
	            ps.setString(4, p.getPhone());
	            ps.executeUpdate();
	            System.out.println("Patient Registered Successfully");
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

}
