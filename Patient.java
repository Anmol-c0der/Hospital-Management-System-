package hospital_management_system;

import java.sql.Connection;
import java.sql.SQLException;
import java.util.Scanner;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class Patient {
	private Connection con;
	private Scanner sc;
	
	public Patient (Connection con, Scanner sc) {
		this.con=con;
		this.sc=sc;
	}
	public void addPatient() {
		
		System.out.print("Enter Patient Name: ");
		String name= sc.nextLine();
		
		System.out.print("Enter Patient Age: ");
        int age = Integer.parseInt(sc.nextLine());  

		System.out.print("Enter Patient Gender: ");
		String gender = sc.nextLine();
		
		try {
			String query ="Insert into patients(name, age, gender) values (?,?,?)";
			PreparedStatement ps= con.prepareStatement(query);
			ps.setString(1, name);
			ps.setInt(2, age);
			ps.setString(3,gender);
			
			int x = ps.executeUpdate();
			if(x>0) {
			System.out.print("Patient record added successfully.");
			}
			else {
				System.out.print("Failed to record added. ");
			}
		} catch (NumberFormatException e) {
			System.out.println("Invalid input. Age must be number ");
		}
		catch(SQLException e) {
			e.printStackTrace();
		}
	}
	public void viewPatient() {
		String query= "select * from patients ";
		try {
			PreparedStatement ps= con.prepareStatement(query);
            ResultSet rs= ps.executeQuery();
            System.out.println("Patients: ");
            System.out.println("*------------------+-------------------+------------+----------*");
            System.out.println(" patients id       +   Name            +  Age       + Gender   *");
            System.out.println("*------------------+-------------------+------------+----------*");
		    while(rs.next()) {
		    	int id =rs.getInt("id");
		    	String name = rs.getString("name");
		    	int age =rs.getInt("age");
		    	String gender = rs.getString("gender");
		    	System.out.printf("|%-19s|%-19s|%-12s|%-10s|\n",id,name,age,gender);
	            System.out.println("*------------------+-------------------+------------+----------*");
 	
		}
		}
		    catch(SQLException e) {
			e.printStackTrace();
		}	
	}

	public boolean getPatientById(int id ) {
		String query ="select * from patients where id = ?";
	try {
		PreparedStatement ps= con.prepareStatement(query);
        ps.setInt(1, id); 
		ResultSet rs= ps.executeQuery();
		if(rs.next()) {
            //System.out.println("DEBUG: Patient FOUND with ID: " + id);
			return true;
		}else {     
			//System.out.println("DEBUG: Patient NOT FOUND with ID: " + id);
			return false;
		}
	}catch(SQLException e) {
		e.printStackTrace();
	}
	return false;
	}
}
