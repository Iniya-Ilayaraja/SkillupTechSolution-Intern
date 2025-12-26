package com.hms.dao;
import com.hms.util.DBConnection;
import java.sql.Connection;
import java.sql.PreparedStatement;

public class AppointmentDAO {
	public void bookAppointment(int pid, String doctor, String date) {
        try {
            Connection con = DBConnection.getConnection();
            String sql = "INSERT INTO appointment(patient_id, doctor_name, date) VALUES (?,?,?)";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setInt(1, pid);
            ps.setString(2, doctor);
            ps.setString(3, date);
            ps.executeUpdate();
            System.out.println("Appointment Booked");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
