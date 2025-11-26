package AutomationPractice.BlogSpot;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class GUIElements {
	
	@Test
	public void SimpleForm() {
		 WebDriver driver = new ChromeDriver();
		 driver.manage().window().maximize();
		 driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		 driver.get("https://testautomationpractice.blogspot.com/");
		 driver.findElement(By.id("name")).sendKeys("Shweta hebballi");
		 driver.findElement(By.id("email")).sendKeys("shweta123@gmail.com");
		 driver.findElement(By.id("phone")).sendKeys("1234567891");
		 driver.findElement(By.id("textarea")).sendKeys("Sahyadri,200,near Sainik school,belgaum-101200");
		 driver.findElement(By.id("female")).click();
		 driver.findElement(By.id("saturday")).click();
		 WebElement Country = driver.findElement(By.id("country"));
		 Select sel1 = new Select(Country);
	     sel1.selectByValue("australia");
	     WebElement Colour = driver.findElement(By.id("colors"));
	     Select sel2 = new Select(Colour);
	     sel2.selectByVisibleText("Green");
	     WebElement Animals = driver.findElement(By.id("animals"));
	     Select sel3 = new Select(Animals);
	     sel3.selectByIndex(0);

	     }
	
@Test
	    public void DynamicTable() {
	        WebDriver driver = new ChromeDriver();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        driver.manage().window().maximize();

	        driver.get("https://testautomationpractice.blogspot.com/");

	        // Locate the web table (ID of the table is 'productTable')
	        WebElement table = driver.findElement(By.xpath("//table[@name='BookTable']"));

	        // Get all rows (including header)
	        List<WebElement> rows = table.findElements(By.xpath(".//tr"));
	        System.out.println("Total rows: " + rows.size());

	        // Iterate through each row
	        for (int i = 0; i < rows.size(); i++) {
	            List<WebElement> cols = rows.get(i).findElements(By.xpath(".//th | .//td"));
	            for (WebElement cell : cols) {
	                System.out.print(cell.getText() + "\t");
	            }
	            System.out.println();
	        }

	        driver.quit();
	    }
	}




