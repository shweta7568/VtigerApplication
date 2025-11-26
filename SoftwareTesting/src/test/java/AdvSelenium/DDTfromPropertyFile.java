package AdvSelenium;

import java.io.FileInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.Test;

public class DDTfromPropertyFile {
	
       @Test
		public void DDT_from_PropertyFile() throws IOException {
	    	 //Step1: Get the java representation object of the physical file
	    	 FileInputStream fis=new FileInputStream("C:\\Users\\Admin\\Desktop\\CommonData.properties");
	    	 
	    	 //step2: Using property class load all the key
	    	 Properties pObj = new Properties();
	    	 pObj.load(fis);
	    	 
	    	 //step3:Get the value based on key
	    	 System.out.println(pObj.getProperty("browser"));
	    	 System.out.println(pObj.getProperty("url"));
	    	 System.out.println(pObj.getProperty("username"));
	    	 System.out.println(pObj.getProperty("password"));
	    	 

	}

}
