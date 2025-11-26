package GenericUtility;

import java.io.FileInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.Random;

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
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class CreateOrgWithIndustry {
	@Test
	public void createOrgWithIndustry() throws Throwable, IOException {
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
		     
		     
		     Row row1 = sh.getRow(1);
			 Cell cell1 = row1.getCell(3);
		     WebElement wbsel = driver.findElement(By.name("industry"));
		     Select sel1 = new Select(wbsel);
		    String Industry = cell1.getStringCellValue();
		     sel1.selectByVisibleText(Industry);
		     
		     Row row2 = sh.getRow(1);
			 Cell cell2 = row2.getCell(4);
		     WebElement wbsel2 = driver.findElement(By.name("accounttype"));
		     Select sel2 = new Select(wbsel2);
		    String Type = cell2.getStringCellValue();
		     sel2.selectByVisibleText(Type);
		     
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
		      
		      //Verify the industries and type info
		      String actIndustry = driver.findElement(By.id("dtlview_Industry")).getText();
		      if (actIndustry.equals(Industry)) {
			    	 System.out.println("Industry is selected");
			     }else System.out.println("Industry is not selected");
		      
		      
		      String actType = driver.findElement(By.id("dtlview_Type")).getText();
		      if (actType.equals(Type)) {
			    	 System.out.println("Type is selected");
			     }else System.out.println("Type is not selected");
		      
		   //signout
		    driver.findElement(By.xpath("//img[@style='padding: 0px;padding-left:5px']")).click();
		   driver.findElement(By.linkText("Sign Out")).click();
		    driver.quit();
		     
	}

}
