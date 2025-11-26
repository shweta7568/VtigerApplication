package AdvSelenium;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

import org.testng.annotations.Test;

public class ReadExpectedDatawithJDBC {
	@Test
	public void readexpecteddata() throws SQLException {
		Connection Conn=null;
		String expectedName = "shweta";
	try {
		//step1:Load/register the database driver
	    Driver driverRef = new com.mysql.jdbc.Driver();
		DriverManager.registerDriver(driverRef);
		
		//Step2:Connect to database
		Conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm","root@%","root");
		
		//step3: Create sql statement
		  Statement stat = Conn.createStatement();
		  
		//step4:Execute select query & get result
		ResultSet result = stat.executeQuery("select * from avengers");
		
		Boolean flag= false;
		//step5: display the result
		while(result.next())
		{
			String ActName = result.getString(2);
			if(expectedName.equals(ActName))
			{
				System.out.println("Expected name is available"+ expectedName);
				flag= true;
			}
		}
		if(flag==false)
		{
			System.out.println("Expected name is not available");
		}
	}
		catch(Exception e) {
		System.out.println("exception handled");
	}
		
		//step6:Close the connection
		System.out.println("Connection made");
		Conn.close();
	
		
	}

}
