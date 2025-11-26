package TestNg;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import Package.ExcelUtility.ExcelUtility;

public class DataProvider {
	@Test(dataProvider = "getData")
	public void getProductInfoTest(String brandname,String productname) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.amazon.in");
		
		//search product
		driver.findElement(By.id("twotabsearchtextbox")).sendKeys(brandname,Keys.ENTER);
		
		//capture product info
		String x = "//span[text()='"+productname+"']/../../../../div[3]/div[1]/div[1]/div[1]/div[1]/div[1]/a/span/span/span[2]";
		String price = driver.findElement(By.xpath(x)).getText();
		System.out.println(price);
		
		driver.quit();
		
		
		
	}
	@org.testng.annotations.DataProvider
	public Object[][] getData() throws IOException, Throwable{
		ExcelUtility eLib = new ExcelUtility();
		int rowCount = eLib.getRowCount("product");
		Object[][] objectArr = new Object[rowCount][2];
		
		for(int i=0;i<rowCount;i++)
		{
			objectArr[i][0]=eLib.getDataFromExcel("product",i+1, 0);
			objectArr[i][1]=eLib.getDataFromExcel("product", i+1, 1);
					
					
		}
		
		return objectArr;
		}

}
