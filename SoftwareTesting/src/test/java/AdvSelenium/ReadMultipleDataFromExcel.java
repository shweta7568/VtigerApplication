package AdvSelenium;

import java.io.FileInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class ReadMultipleDataFromExcel {
	
	@Test
	public void ReadMultipleDataFromExcel() throws IOException {
		FileInputStream fis  = new FileInputStream("C:/Users/Admin/Desktop/Tekpyramid/testScriptdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		          Sheet sh = wb.getSheet("Sheet1");
		         int rowcount =sh.getLastRowNum();
		         for(int i=0;i<=rowcount;i++)
		         {
		        	  Row row = sh.getRow(i);
		        	  String column1Data = row.getCell(0).toString();
		        	  String column2Data = row.getCell(1).toString();
		        	  System.out.println(column1Data +"\t" + column2Data);
		        	 
		         }
		         wb.close();
	}

}
