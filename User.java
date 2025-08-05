package hospital_management_system;

import java.sql.*;

public class User {
	private Connection con;
	
	public User(Connection con) {
		this.con=con;
	}
	
	public boolean register(String username, String password, String role)
	{
		String query = "insert into user(userName,password,role) values(?,?,?)";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, username);
			ps.setString(2, password);
			ps.setString(3, role);
			int result = ps.executeUpdate();
			return result >0;
			//ResultSet rs = ps.executeQuery();
		}catch (SQLException e) {
			System.out.println("Username already exists.");
		}catch(Exception e) {              //error in this line 
			e.printStackTrace();
		}
		return false;
	}
	
	public String login(String username, String password) {
		String query = "select * from user where username = ? and password = ?";
		try {
			PreparedStatement ps = con.prepareStatement(query);
			ps.setString(1, username);
			ps.setString(2, password);
			ResultSet rs = ps.executeQuery();
			if(rs.next()) {
				System.out.println("Login successful as " +rs.getString("role"));
				return rs.getString("role");
			}else {
				System.out.println("Invalid credentials");
			}
		}catch(SQLException e) {
			e.printStackTrace();
		}
		return null;
	}
}
