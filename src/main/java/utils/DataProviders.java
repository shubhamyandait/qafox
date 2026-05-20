package utils;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.DataProvider;

public class DataProviders {

	@DataProvider(name="LoginData")
	public String[][] getData() throws EncryptedDocumentException, IOException {
		//excel path
		String path=".\\testData\\QaFoxTestData.xlsx";
		
		ExcelUtils exl=new ExcelUtils(path);
										//sheetname
		int totalrows=exl.getRowCount("Login_Test_Data");
		
									// sheetname, rownum
		int totalcells=exl.getCellCount("Login_Test_Data", 1);
		
		String logindata[][]=new String[totalrows][totalcells];
		
		for(int i=1;i<=totalrows;i++) {
			for(int j=0;j<totalcells;j++) {
				logindata[i-1][j]=exl.getCellData("Login_Test_Data", i, j);
			}
		}
		return logindata;
	}
	
	
}
