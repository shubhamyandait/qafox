package utils;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {

	public String path;
	public FileInputStream file;
	public Workbook workbook;
	public Sheet sh;
	public Row row;
	public Cell cell;
	
	public ExcelUtils(String path)
	{
		this.path=path;
	}
	
	public int getRowCount(String sheetName) throws EncryptedDocumentException, IOException
	{	
		file=new FileInputStream(path);
		workbook = WorkbookFactory.create(file);
		sh=workbook.getSheet(sheetName);
		int rowCount = sh.getLastRowNum();
		workbook.close();
		file.close();
		return rowCount;
	}
	
	public int getCellCount(String sheetName, int rownum) throws IOException
	{
		file=new FileInputStream(path);
		workbook = WorkbookFactory.create(file);
		sh = workbook.getSheet(sheetName);
		row = sh.getRow(rownum);
		int cellCount = row.getLastCellNum();
		workbook.close();
		file.close();
		return cellCount;
	}
	
	public String getCellData(String sheetName, int rownum, int cellnum) throws EncryptedDocumentException, IOException {
		
		file=new FileInputStream(path);
		workbook = WorkbookFactory.create(file);
		sh = workbook.getSheet(sheetName);
		row = sh.getRow(rownum);
		cell = row.getCell(cellnum);
		
		DataFormatter formatter=new DataFormatter();
		String data;
		try {
		data = formatter.formatCellValue(cell);
		}catch(Exception e) {
			data="";
		}
		workbook.close();
		file.close();
		return data;
	}
	
	
}
