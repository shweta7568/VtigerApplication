package AdvSelenium;

import java.io.FileInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class WriteDataBackToExcel {
	@Test
	public void writeDataBackToExcel() throws EncryptedDocumentException, IOException {
		
		FileInputStream fis = new FileInputStream("C:/Users/Admin/Desktop/Tekpyramid/testScriptdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh =  wb.getSheet("org");
		Row row = sh.getRow(1);
		Cell cell = row.createCell(4);
		
		cell.setCellType(CellType.STRING);
		cell.setCellValue("Fail");
		
		FileOutputStream fos = new FileOutputStream("C:/Users/Admin/Desktop/Tekpyramid/testScriptdata.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("====Executed====");
	}
		


}
