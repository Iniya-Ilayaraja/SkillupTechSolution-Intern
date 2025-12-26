package com.hms.model;

public class Appointment {
	 private int appointmentId;
	    private int patientId;
	    private String doctorName;
	    private String appointmentDate;

	    // Constructor
	    public Appointment(int appointmentId, int patientId, String doctorName, String appointmentDate) {
	        this.appointmentId = appointmentId;
	        this.patientId = patientId;
	        this.doctorName = doctorName;
	        this.appointmentDate = appointmentDate;
	    }

	    // Getters
	    public int getAppointmentId() {
	        return appointmentId;
	    }

	    public int getPatientId() {
	        return patientId;
	    }

	    public String getDoctorName() {
	        return doctorName;
	    }

	    public String getAppointmentDate() {
	        return appointmentDate;
	    }
}
