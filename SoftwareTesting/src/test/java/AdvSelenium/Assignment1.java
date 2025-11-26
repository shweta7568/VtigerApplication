package AdvSelenium;

import java.io.FileInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Assignment1 {
     @Test
	public void ReadData() throws IOException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get("https://www.flipkart.com/search?q=mobiles&otracker=search&otracker1=search&marketplace=FLIPKART&as-show=on&as=off");
        List<WebElement> MobileNames = driver.findElements(By.xpath("//div[@class='tUxRFH']//div[@class='KzDlHZ']"));
        List<WebElement> MobilePrice = driver.findElements(By.xpath("//div[@class='tUxRFH']//div[@class='Nx9bqj _4b5DiR']"));
        int size = Math.min(MobileNames.size(), MobilePrice.size());
        FileInputStream fis = new FileInputStream("C:\\Users\\Admin\\Desktop\\Tekpyramid\\testScriptdata.xlsx");
        Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Flipkart");
        for (int i = 0; i < size; i++) {
        	Row row = sh.getRow(i);
        	if (row == null) {                      
                row = sh.createRow(i);
            }
       
        
        	  Cell nameCell = row.createCell(0);
              nameCell.setCellType(CellType.STRING);
              nameCell.setCellValue(MobileNames.get(i).getText());

              Cell priceCell = row.createCell(1);
              priceCell.setCellType(CellType.STRING);
              priceCell.setCellValue(MobilePrice.get(i).getText());
          }

          fis.close();

          
          FileOutputStream fos = new FileOutputStream("C:\\Users\\Admin\\Desktop\\Tekpyramid\\testScriptdata.xlsx");
          wb.write(fos);
          fos.close();
          wb.close();

          driver.quit();
          System.out.println(" Mobile data written successfully!");
        }

}


