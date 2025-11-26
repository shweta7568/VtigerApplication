package genericUtility2;

import java.io.FileInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.IOException;
import java.time.Duration;
import java.util.Iterator;
import java.util.Properties;
import java.util.Random;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Test;

public class CreateContactWithOrg {
	@Test
	public void createContactWithOrg() throws IOException {
		Random random= new Random();
		int RandomInt = random.nextInt(50000);
			
			
			 FileInputStream fis=new FileInputStream("C:\\Users\\Admin\\Desktop\\CommonData.properties");
		   	 Properties pObj = new Properties();
		   	 pObj.load(fis);
		   	 String Browser=pObj.getProperty("browser");
		   	 String Url=pObj.getProperty("url");
		   	 String UserName= pObj.getProperty("username");
		   	String Password= pObj.getProperty("password");
		     WebDriver driver = null;
		     if(Browser.equals("chrome"))
		     {
		    	 driver = new ChromeDriver();
		     }else if(Browser.equals("edge"))
		     {
		    	 driver=new EdgeDriver();
		     }else
		     { 
		    	 driver=new FirefoxDriver();
		     }
		     driver.get(Url);
		     driver.manage().window().maximize();
		     driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		     driver.findElement(By.name("user_name")).sendKeys(UserName);
		     driver.findElement(By.name("user_password")).sendKeys(Password);
		     driver.findElement(By.id("submitButton")).click();
		     driver.findElement(By.linkText("Organizations")).click();
		     driver.findElement(By.xpath("//img[@title='Create Organization...']")).click();
		     
		     //Organization name from excel
		     FileInputStream fis1 = new FileInputStream("C:/Users/Admin/Desktop/Tekpyramid/testScriptdata.xlsx");
				
				//step2: Open workbook in read mode
				Workbook wb = WorkbookFactory.create(fis1);
				
				//step3: get the control of the "org" sheet
				Sheet sh =  wb.getSheet("org");
				
				//step4: get the control of the "1st" row
				Row row = sh.getRow(1);
				
				//step5: get the control of the "2nd" cell and read the string data
				Cell cell = row.getCell(1);
				String data = cell.getStringCellValue();

		     String OrgName = data+RandomInt;
		     driver.findElement(By.name("accountname")).sendKeys(OrgName);
		     driver.findElement(By.name("button")).click();
		     WebElement OrganizationName = driver.findElement(By.xpath("//span[@class='dvHeaderText']"));
		     if (OrganizationName.getText().contains(OrgName)) {
		    	 System.out.println("The Header conatins the organization name");
		     }else System.out.println("The header does not contain organization name");
		     
		     //verify header orgName info expected result
		      String actOrgName = driver.findElement(By.id("dtlview_Organization Name")).getText();
		      if (actOrgName.equals(OrgName)) {
			    	 System.out.println("The Header conatins the organization name PASS");
			     }else System.out.println("The header does not contain organization name FAIL");
		      
		      driver.findElement(By.linkText("Contacts")).click();
			  driver.findElement(By.xpath("//img[@title='Create Contact...']")).click();
			  Row row1 = sh.getRow(1);
				
				//step5: get the control of the "2nd" cell and read the string data
				Cell cell1 = row1.getCell(6);
				String data1 = cell1.getStringCellValue();

		     String LastName = data1+RandomInt;
		     driver.findElement(By.name("lastname")).sendKeys(LastName);
		     driver.findElement(By.xpath("//input[@name=\"account_name\"]/following-sibling::img")).click();
		     
		   //switch to child window
		     Set<String> set = driver.getWindowHandles();
		     Iterator<String> it = set.iterator();
		     while(it.hasNext())
		     {
		    	 String WindowId = it.next();
		    	 driver.switchTo().window(WindowId);
		    	 String actURL = driver.getCurrentUrl();
		    	 if(actURL.contains("module=Accounts")) {
		    		 break;
		    	 }
		     }
		     
		     driver.findElement(By.name("search_text")).sendKeys(OrgName);
		     driver.findElement(By.name("search")).click();
		     driver.findElement(By.xpath("//a[text()='"+OrgName+"']")).click();
		     
		     //switch to parent window
		     Set<String> set1 = driver.getWindowHandles();
		     Iterator<String> it1 = set1.iterator();
		     while(it1.hasNext())
		     {
		    	 String WindowId = it1.next();
		    	 driver.switchTo().window(WindowId);
		    	 String actURL = driver.getCurrentUrl();
		    	 if(actURL.contains("module=Contacts")) {
		    		 break;
		    	 }
		     }
		     driver.findElement(By.name("button")).click();
		     
		     //Verify Orgname in contacts page
		     WebElement OrganizationNameInContactsPage = driver.findElement(By.id("mouseArea_Organization Name"));
		     if (OrganizationNameInContactsPage.getText().contains(OrgName)) {
		    	 System.out.println("The contact conatins the organization name");
		     }else System.out.println("The contact does not contain organization name");
		   
			     
			     
		     
		    driver.findElement(By.xpath("//img[@style='padding: 0px;padding-left:5px']")).click();
		    driver.findElement(By.linkText("Sign Out")).click();
		    driver.quit();
		     
		
	}

}
