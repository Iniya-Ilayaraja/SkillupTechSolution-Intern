package com.hms.model;

public class Patient {
	 private int id;
	    private String name;
	    private int age;
	    private String gender;
	    private String phone;

	    public Patient(String name, int age, String gender, String phone) {
	        this.name = name;
	        this.age = age;
	        this.gender = gender;
	        this.phone = phone;
	    }

	    public String getName() { return name; }
	    public int getAge() { return age; }
	    public String getGender() { return gender; }
	    public String getPhone() { return phone; }

}
