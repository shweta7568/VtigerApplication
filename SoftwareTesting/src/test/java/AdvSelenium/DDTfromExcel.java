package AdvSelenium;

import java.io.FileInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class DDTfromExcel {

	@Test
	public void ReadDataFromExcel() throws IOException {
		
		//step:1 get the Excel path location and java object of the physical file
		FileInputStream fis = new FileInputStream("C:/Users/Admin/Desktop/Tekpyramid/testScriptdata.xlsx");
		
		//step2: Open workbook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		
		//step3: get the control of the "org" sheet
		Sheet sh =  wb.getSheet("org");
		
		//step4: get the control of the "1st" row
		Row row = sh.getRow(1);
		
		//step5: get the control of the "2nd" cell and read the string data
		Cell cell = row.getCell(2);
		String data = cell.getStringCellValue();
		System.out.println(data);
		
		//step6: close the workbook
		wb.close();
	}
}
