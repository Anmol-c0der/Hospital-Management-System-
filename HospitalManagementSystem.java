package hospital_management_system;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class HospitalManagementSystem {
	 private static final String url = "jdbc:mysql://localhost:3306/hospital";
     private static final String userName = "root";
     private static final String password ="Anmol@*10"; 

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		
       try {
    	   Class.forName("com.mysql.cj.jdbc.Driver");
       }catch(ClassNotFoundException e) {
       e.printStackTrace();
        }
       
	try {
		Connection con = DriverManager.getConnection(url,userName, password);
		
	    User user = new User(con);
	    
	    System.out.println("Welcome to HOSPITAL MANAGEMENT SYSTEM ");
	    System.out.println("1. Register ");
	    System.out.println("2. Login ");
	    System.out.println(" Enter your choice: ");
	    int option = sc.nextInt();
	    sc.nextLine();
	    
	    String role = null;
	    if(option ==1) {
		    System.out.println("Enter username: ");
		    String username=sc.nextLine();
		    System.out.println("Enter password: ");
		    String password = sc.nextLine();
		    System.out.println("Enter role(doctor/patient): ");
		    role = sc.nextLine();

        if(user.register(username, password, role)) {
    	    System.out.println(" Register successfully. Please login now.");
        }else {
    	    System.out.println(" Registration failed. ");
    	    return;
        }
        
	    System.out.println("Enter username: ");
	    String un = sc.nextLine();
	    System.out.println("Enter password: ");
	    String pwd = sc.nextLine();
	    role = user.login(username, password);
        if (role ==null) {
        	return;
        }
	    }

	    Patient patient = new Patient(con, sc);
	    Doctor doctor = new Doctor(con);
	    Appointment appointment = new Appointment(con,sc,patient,doctor);
	    
	    while(true) {
	    	System.out.println(" HOSPITAL MANAGEMENT SYSTEM ");
	    	System.out.println(" 1. Add Patients ");
	    	System.out.println(" 2. View Patient ");
	    	System.out.println(" 3. View Doctor ");
	    	System.out.println(" 4. Book Appointment ");
	    	System.out.println(" 5. View Appointment ");
	    	System.out.println(" 6. Exit ");
	    	System.out.println(" Enter your choice ");
	    	int choice = sc.nextInt();
            sc.nextLine();

            switch(choice)
            {
            case 1:
            	patient.addPatient();
            	System.out.println();
            	break;
            case 2:
            	patient.viewPatient();
            	System.out.println();
            	break;
            case 3:
            	doctor.viewDoctor();
            	System.out.println();
            	break;
            case 4:
                appointment.bookAppointment(patient, doctor,con, sc);
            	System.out.println();
            	break;
            case 5:
            	appointment.viewAppointment();
            	System.out.println();
            case 6:
            	return;
            default:
    	    	System.out.println(" Please!!...Enter valid choice ");
            }
	    }
	}catch(SQLException e) {
		e.printStackTrace();
	  }     
	}
		
	}


