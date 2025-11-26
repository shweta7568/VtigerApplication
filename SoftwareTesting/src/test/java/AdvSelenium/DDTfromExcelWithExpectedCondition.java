package AdvSelenium;

import java.io.FileInputStream;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.testng.annotations.Test;

public class DDTfromExcelWithExpectedCondition {

	@Test
	public void DDTfromExpectedCondition() throws EncryptedDocumentException, IOException {
		String ExpectedTestId = "tc_03";
		String Data1 = "";
		String Data2 = "";
		String Data3 = "";
		Boolean Flag =false;
		
		FileInputStream fis = new FileInputStream("C:/Users/Admin/Desktop/Tekpyramid/testScriptdata.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("org");
		int rowCount = sh.getLastRowNum();
	
		for(int i=0;i<=rowCount;i++)
		{
			String Data = "";
			try {
				Data=sh.getRow(i).getCell(0).toString();
				if(Data.equals(ExpectedTestId))
				{
					Data1=sh.getRow(i).getCell(0).toString();
					Data2 = sh.getRow(i).getCell(1).toString();
					Data3 = sh.getRow(i).getCell(2).toString();
					Flag = true;
				}
				
			} catch (Exception e) {
				// TODO: handle exception
			}
			
		}
		if(Flag==true)
		{
			System.out.println(Data1 + "\t" +Data2+ "\t" +Data3);
			
		}
		else System.out.println(ExpectedTestId+"is not available");
		
		wb.close();
		fis.close();
	}
}
