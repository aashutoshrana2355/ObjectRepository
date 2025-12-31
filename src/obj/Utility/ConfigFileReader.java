package obj.Utility;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ConfigFileReader {
	Properties pro;
	
	public ConfigFileReader()
	{
		try {
			File src = new File("C:\\SeleniumPrograms\\ObjectRepository\\Properties File\\config.property");
			FileInputStream fis = new FileInputStream(src);
			pro = new Properties();
			pro.load(fis);
		} catch (Exception e)
		{
			System.out.println("Exception is...."+e.getMessage());
		}
	}
	public String getChromePath() {
		String path = pro.getProperty("ChromeDriver");
		return path;
	}
	
	public String getAppURL()
	{
		String url=pro.getProperty("baseUrl");
		return url;
	}
	
	public String UName()
	{
		String uname=pro.getProperty("Uname");
		return uname;
	}
	
	public String PWord()
	{
		String Pswd=pro.getProperty("Psd");
		return Pswd;
	}
	
	public String SignButton()
	{
		String Button=pro.getProperty("SignIn");
		return Button;
	}
	
	public String ExcelPathU() throws Exception
	{
		File src = new File("C:\\SeleniumPrograms\\ObjectRepository\\ExcelSheet\\Book 2 (1).xlsx");
		FileInputStream fis = new FileInputStream(src);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet1 =wb.getSheetAt(0);
		
		String data0 = sheet1.getRow(0).getCell(0).getStringCellValue();
		return data0;
	}
	
	public String ExcelPathP() throws Exception
	{
		File src = new File("C:\\SeleniumPrograms\\ObjectRepository\\ExcelSheet\\Book 2 (1).xlsx");
		FileInputStream fis = new FileInputStream(src);
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sheet1 =wb.getSheetAt(0);
		
		String data0 = sheet1.getRow(0).getCell(1).getStringCellValue();
		return data0;
	}
	
	
}
