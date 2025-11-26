package AdvSelenium;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.Test;

public class UpdateDataWithJDBC {
	@Test
	public void UpdateDatawithNonSQLQuery() throws Throwable {
		Connection Conn=null;
		int result=0;
		try {
		//step1:Load/register the database driver
	    Driver driverRef = new com.mysql.jdbc.Driver();
		DriverManager.registerDriver(driverRef);
		
		//Step2:Connect to database
		Conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm","root@%","root");
		
		//step3: Create sql statement
		  Statement stat = Conn.createStatement();
		  
		//step4:Execute select query & get result
		result = stat.executeUpdate("INSERT INTO avengers (Id_Avengers, Name, Team, status, Created) VALUES ('10', 'Ramya', 'lavender', 'completed', '19-07-2024')");
		
		}
		catch(Exception e)
		{
			System.out.println("Exception Handled");
		}
		//step6:Close the connection
		finally {
			System.out.println("Connection made");
			System.out.println(result);
		    Conn.close();
		
		
		}
		
		
	}

}
