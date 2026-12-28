package utilities;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import constant.Constant;

public class ExcelUtilities {
	static FileInputStream f; //to read the excel file from the system
	static XSSFWorkbook w;  // to represent  the entire excel workbook
	static XSSFSheet sh; // to represent one sheet from the entire sheet(sheet 1)
	//Static Method 1 String
	public static String readStringData(int row, int col, String sheet) throws IOException { // to read String data
		f = new FileInputStream(Constant.EXCEL_FILE); // Opens the excel file from the given location
		w = new XSSFWorkbook(f); // to load the excel file into mememory using apache poi(library)
		sh = w.getSheet(sheet); // to select a sheet named sheet 1 from the excel sheet
		XSSFRow r = sh.getRow(row); //to get the row based on the row number
		XSSFCell c = r.getCell(col);  //to get cell in that row based on column number 
 		return c.getStringCellValue(); //to return  string in text format

		}
//Static Method 2 Integer
		public static String readIntegerData(int row, int col, String sheet) throws IOException { // to read integer data
		f = new FileInputStream(Constant.EXCEL_FILE);
		w = new XSSFWorkbook(f);
		sh = w.getSheet(sheet);
		XSSFRow r = sh.getRow(row);
		XSSFCell c = r.getCell(col);
		int val = (int) c.getNumericCellValue(); //convert double to int using typecasting
		return String.valueOf(val); //convert int to string using valueOf() method


		}
}
