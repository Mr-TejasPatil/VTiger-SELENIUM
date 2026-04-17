package genericUtility;



import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;


/**
 * 
 */
public class ExcelUtility {
	
	
	public String getDataFromExcel(String sheetName, int rowIndex, int cellIndex) throws EncryptedDocumentException, IOException{
		
		FileInputStream fis = new FileInputStream(IPathUtility.excelPath);
		
		Workbook workbook = WorkbookFactory.create(fis);
		
		Cell c = workbook.getSheet(sheetName).getRow(rowIndex).getCell(cellIndex);
		
		DataFormatter df = new DataFormatter();
		
		String formatCellValue = df.formatCellValue(c);
		
		return formatCellValue;
	}
	

	
	
	
	/**
	 * 
	 * @param sheet
	 * @param startRowIndex
	 * @param startCellIndex
	 * @return
	 * @throws EncryptedDocumentException
	 * @throws IOException
	 */
	 public List<String> getFetchMultipleDataFromExcelSheet(String sheetName, int startRowIndex, int startCellIndex) throws EncryptedDocumentException, IOException{
		 
		 
		 FileInputStream fis = new FileInputStream(IPathUtility.excelPath);
		 
		 Workbook wb = WorkbookFactory.create(fis);
		 
		 Sheet sheets = wb.getSheet(sheetName);
		
		 DataFormatter df = new DataFormatter();
		 
		 
		 List<String> arr = new ArrayList<String>();
		  
		  for(int i =startRowIndex; i<sheets.getLastRowNum(); i++ ) {
			  
			  Row r = sheets.getRow(i);
			  for(int j=startCellIndex; j<r.getLastCellNum(); j++) {
				  
				  Cell c = r.getCell(j);
				  
				  String value = df.formatCellValue(c);
				  
				  arr.add(value);
				  
			  }
			  
			 
		  }
		  
		  return arr;
	}
	 
	 /**
	  * 
	  * @param sheetName
	  * @param rowIndex
	  * @param cellIndex
	  * @param value
	  * @throws EncryptedDocumentException
	  * @throws IOException
	  */
	 public void writeDataToExcel(String sheetName, int rowIndex, int cellIndex, String value) throws EncryptedDocumentException, IOException {
		 
		 
		 FileInputStream fis = new FileInputStream(IPathUtility.excelPath);
			
			Workbook wb = WorkbookFactory.create(fis);
			
			Sheet sheet = wb.getSheet(sheetName);
			  
			  
			 Row r = sheet.getRow(rowIndex);
			
			  Cell c = r.createCell(cellIndex);
			  
			  c.setCellValue(value);
			  
			  FileOutputStream fos = new FileOutputStream(IPathUtility.excelPath);

			  wb.write(fos);
		 
		 
	 }

}
