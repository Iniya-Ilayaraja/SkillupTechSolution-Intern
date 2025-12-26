package com.hms.model;

public class Bill {
	  private int billId;
	    private int patientId;
	    private double amount;
	    private String description;

	    // Constructor
	    public Bill(int billId, int patientId, double amount, String description) {
	        this.billId = billId;
	        this.patientId = patientId;
	        this.amount = amount;
	        this.description = description;
	    }

	    // Getters
	    public int getBillId() {
	        return billId;
	    }

	    public int getPatientId() {
	        return patientId;
	    }

	    public double getAmount() {
	        return amount;
	    }

	    public String getDescription() {
	        return description;
	    }

}
