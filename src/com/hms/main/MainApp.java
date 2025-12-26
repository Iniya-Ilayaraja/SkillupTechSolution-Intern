package com.hms.main;
import java.util.Scanner;
import com.hms.dao.*;
import com.hms.model.Patient;

public class MainApp {
	 public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);
	        PatientDAO pdao = new PatientDAO();
	        AppointmentDAO adao = new AppointmentDAO();
	        BillDAO bdao = new BillDAO();

	        while (true) {
	            System.out.println("\n1.Add Patient\n2.Book Appointment\n3.Generate Bill\n4.Exit");
	            int choice = sc.nextInt();

	            switch (choice) {
	                case 1:
	                    sc.nextLine();
	                    System.out.print("Name: ");
	                    String name = sc.nextLine();
	                    System.out.print("Age: ");
	                    int age = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Gender: ");
	                    String gender = sc.nextLine();
	                    System.out.print("Phone: ");
	                    String phone = sc.nextLine();

	                    pdao.addPatient(new Patient(name, age, gender, phone));
	                    break;

	                case 2:
	                    System.out.print("Patient ID: ");
	                    int pid = sc.nextInt();
	                    sc.nextLine();
	                    System.out.print("Doctor Name: ");
	                    String doc = sc.nextLine();
	                    System.out.print("Date: ");
	                    String date = sc.nextLine();

	                    adao.bookAppointment(pid, doc, date);
	                    break;

	                case 3:
	                    System.out.print("Patient ID: ");
	                    int bid = sc.nextInt();
	                    System.out.print("Amount: ");
	                    double amt = sc.nextDouble();
	                    sc.nextLine();
	                    System.out.print("Description: ");
	                    String desc = sc.nextLine();

	                    bdao.generateBill(bid, amt, desc);
	                    break;

	                case 4:
	                    System.out.println("Thank you for using Hospital Management System\r\n"
	                    		+ "Application Closed\r\n"
	                    		+ "");
	            }
	        }
	    }
}
