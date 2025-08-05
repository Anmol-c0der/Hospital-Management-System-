package hospital_management_system;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Appointment {
	
 private Connection con;
 private Scanner sc;
 private Patient patient;
 private Doctor doctor;
 
 public Appointment(Connection con, Scanner sc, Patient patient, Doctor doctor) {
	 this.con=con;
	 this.sc=sc;
	 this.patient=patient;
	 this.doctor=doctor;
 }
 
 public void viewAppointment() {
	 String query ="select a.id as appointment_id, p.name as patient_name, d.name as doctor_name,"
	 		+ "d.specialization,a.appointment_date "
	 		+ "from appointments a "
	 		+ "join patients p on a.patient_id=p.id "
	 		+ "join doctors d on a.doctor_id=d.id"
	 		+ " order by a.appointment_date ";
	 try {
		PreparedStatement ps = con.prepareStatement(query);
	    ResultSet rs= ps.executeQuery();
	    
        System.out.println("\nBooked Appointments:");
        System.out.println("+---------------+--------------------+--------------------+-----------------+----------------+");
        System.out.printf("| %-13s | %-18s | %-18s | %-15s | %-14s |\n",
                          "Appointment ID", "Patient Name", "Doctor Name", "Specialization", "Date");
        System.out.println("+---------------+--------------------+--------------------+-----------------+----------------+");

        int count=0;
        while(rs.next()) {
        	count++;
        	int appId = rs.getInt("appointment_id");
        	String patientName = rs.getString("patient_name");
        	String doctorName = rs.getString("doctor_name");
        	String specialization = rs.getString("specialization");
        	String date= rs.getString("appointment_date");
        	
        	System.out.printf("| %-13d | %-18s | %-18s | %-15s | %-14s |\n",
                    appId, patientName, doctorName, specialization, date);
            }
      
            System.out.println("+---------------+--------------------+--------------------+-----------------+----------------+");
            if (count==0) {
            	System.out.println("No appointment booked yet!!...");
            }

	 } catch (SQLException e) {
		// TODO Auto-generated catch block
		e.printStackTrace();
	}
	 
 }
 public static void bookAppointment(Patient patient, Doctor doctor, Connection con, Scanner sc)
	{
 	System.out.println(" Enter patient ID:  ");
 	int patientId = sc.nextInt();
 	
 	 if (!patient.getPatientById(patientId)) {
          System.out.println("Patient ID not found!");
          return;
      }
 	
 	System.out.println(" Enter doctor ID:  ");
 	int doctorId = sc.nextInt();
 	
 	 if (!doctor.getDoctorById(doctorId)) {
          System.out.println("Doctor ID not found!");
          return;
      }

 	System.out.println(" Enter appointment date (YYYY-MM-DD): ");
     String appointmentDate = sc.next();
     
     if (!appointmentDate.matches("\\d{4}-\\d{2}-\\d{2}")) {
         System.out.println(" Invalid date format. Please use YYYY-MM-DD.");
         return;
     }
  
     if(patient.getPatientById(patientId) && doctor.getDoctorById(doctorId)) {
 	if(checkDoctorAvailability(doctorId,appointmentDate, con )) {
 	   String appointmentQuery = "insert into appointments(patient_id, doctor_id, appointment_date) values(?,?,?)";
 	   try {
 		   PreparedStatement ps = con.prepareStatement(appointmentQuery);
 		  // PreparedStatement prepareStatement;
		       ps.setInt(1,patientId);
			   ps.setInt(2,doctorId);
			   ps.setString(3,appointmentDate);
			   
			int rowAffected = ps.executeUpdate();
			if (rowAffected >0) {
			    System.out.print("Appointment Booked Successfully!!...");
			}
			else {
				 System.out.print(" Failed to Booked Appointment!!...");
			}   
 	   }catch(SQLException e) {
 	        System.out.println(" Database Error: Could not book appointment.");
 	   e.printStackTrace();
 	     }
 	    }
 	  }  
    }

 public static boolean checkDoctorAvailability(int doctorId, String appointmentDate, Connection con) {
		String query = "select count(*) from appointments where doctor_id = ? and appointment_date = ?";
		try {
			PreparedStatement ps =con.prepareStatement(query);
			ps.setInt(1, doctorId);
			ps.setString(2,appointmentDate );
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				int count = rs.getInt(1);
				if(count ==0) {
					return true;
				}else {
					return false;
				}
			}
		}catch (SQLException e) {
			e.printStackTrace();
		}
		return false;
	}
}
