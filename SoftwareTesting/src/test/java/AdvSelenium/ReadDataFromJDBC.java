package AdvSelenium;

import java.sql.Connection;
import java.sql.Driver;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;

import com.mysql.jdbc.*;

import org.testng.annotations.Test;

public class ReadDataFromJDBC {
	@Test
	public void readDataWithJDBC() throws Throwable {
		
		//step1:Load/register the database driver
	    Driver driverRef = new com.mysql.jdbc.Driver();
		DriverManager.registerDriver(driverRef);
		
		//Step2:Connect to database
		Connection Conn = DriverManager.getConnection("jdbc:mysql://49.249.28.218:3333/ninza_hrm","root@%","root");
		
		//step3: Create sql statement
		  Statement stat = Conn.createStatement();
		  
		//step4:Execute select query & get result
		ResultSet result = stat.executeQuery("select * from avengers");
		
		
		//step5: display the result
		while(result.next())
		{
			System.out.println(result.getString(1)+"\t"+result.getString(2)+"\t"+result.getString(3)+"\t"+result.getString(4));
		}
		
		
		//step6:Close the connection
		System.out.println("Connection made");
		Conn.close();
	
		  
		
		}
		
}
