package javajdbc;

import java.lang.*;

public class Employee {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String url="jdbc:mysql://localhost:3306/?user=root";
		String user="root";
		String password="root";
		String query="Select *from employee";
		
		try {
			Class.forName("");
			Connection con=DriverManager.getConnection(url,user,password);
			Statement stmt=con.createStatement();
			ResultSet rs= stmt.executeQuery(query);
			
			
		while(rs.next()){
			System.out.println("id :"+rs.getInt(1) + " Name :"+rs.getString(2)+" Age :"+rs.getInt(3));
				
		}
			
      
			 con.close();
			
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		

	}

}

