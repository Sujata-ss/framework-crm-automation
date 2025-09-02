package exceloperations;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class GetDataFromExcelFile {

	public static void main(String[] args) throws EncryptedDocumentException, IOException {
		
		
		FileInputStream fis= new FileInputStream("C:\\Users\\sensu\\eclipse-workspace\\vtiger-crm-framework-A11\\src\\test\\resources\\Datafile\\organisation.xlsx");

		Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Organisation");   // sheet name in Excel
        
        int rowCount = sh.getPhysicalNumberOfRows();  // count rows
        
        // Loop through all rows
        for (int i = 0; i < rowCount; i++) {
            Row row = sh.getRow(i);
            
            String orgName = row.getCell(0).toString();  // Organisation
            String empName = row.getCell(1).toString();  // Employee
            String phone   = row.getCell(2).toString();  // Phone
            String email   = row.getCell(3).getStringCellValue(); // Email
            
            
            System.out.println(orgName + " - " + empName + " - " + phone + "-" + email);
        }
        
        int lastRow=sh.getLastRowNum();
        System.out.println(lastRow);
        
        for(int i=1;i<=lastRow;i++) {
        	String v1=sh.getRow(i).getCell(0).getStringCellValue();
        	System.out.println(v1);
        }
        
        
        wb.close();
        fis.close();
		
	}
}	
		
		
		
		
		
		
		/*
		Workbook wb= WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("Organisation");
		Row row=sh.getRow(3);
		Cell cell=row.getCell(3);
		
		String v1=sh.getRow(0).getCell(0).getStringCellValue();
		String v2=sh.getRow(1).getCell(1).getStringCellValue();
		double v3=sh.getRow(2).getCell(2).getNumericCellValue();
		

	//	String v2=sh.getRow(4).getCell().getStringCellValue();
		//String v2=sh.getRow(5).getCell(1).getStringCellValue();

		System.out.println(v1);
		System.out.println(v2);
		System.out.println(v3);
		
		*/
		
     /*   Workbook wb = WorkbookFactory.create(fis);
        Sheet sh = wb.getSheet("Organisation");  // Sheet name in your Excel
        
        // Example: reading specific cells
        String orgName = sh.getRow(0).getCell(0).getStringCellValue(); // Organisation Name (Header)
        String employee = sh.getRow(1).getCell(1).getStringCellValue(); // Employee (Sujata)
        String phoneNo = sh.getRow(1).getCell(2).toString(); // Phone as string
        
        System.out.println("Organisation Name: " + orgName);
        System.out.println("Employee: " + employee);
        System.out.println("Phone No: " + phoneNo);
        
        // ✅ If you want to read ALL rows and columns
        int rowCount = sh.getPhysicalNumberOfRows();
        
        for (int i = 0; i < rowCount; i++) {
            Row row = sh.getRow(i);
            if (row == null) continue;
            
            int cellCount = row.getPhysicalNumberOfCells();
            for (int j = 0; j < cellCount; j++) {
                Cell cell = row.getCell(j);
                if (cell == null) continue;
                
                // Read any type of cell safely
                DataFormatter df = new DataFormatter();
                String cellValue = df.formatCellValue(cell);
                System.out.print(cellValue + "\t");
            }
            System.out.println();
        }
        
        wb.close();
        fis.close();
		*/
		
		
		
		
		
	


