package Package.ExcelUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;


import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	
	public String getDataFromExcel(String sheetName, int rowNum, int celNum) throws Throwable, Throwable {
		FileInputStream fis= new FileInputStream("./TestData/DataProvider.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(celNum).getStringCellValue();
		wb.close();
		return data;
	}
	
	public int getRowCount(String sheetName) throws Throwable, IOException {
		FileInputStream fis = new FileInputStream("./TestData/DataProvider.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();
		wb.close();
		return rowCount;
		
	}
	
	public void setDataInToExcel(String sheetName,int rowNum,int CelNum,String data) throws Throwable {
		FileInputStream fis=new FileInputStream("./TestData/DataProvider.xlsx");
		Workbook wb= WorkbookFactory.create(fis);
		wb.getSheet(sheetName).getRow(rowNum).getCell(CelNum).setCellValue(data);
		FileOutputStream fos=new FileOutputStream("./TestData/DataProvider.xlsx");
		wb.write(fos);
		wb.close();
		
		
		
	}

}
