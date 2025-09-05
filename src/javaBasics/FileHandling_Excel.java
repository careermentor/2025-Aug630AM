package javaBasics;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.*;
public class FileHandling_Excel 
{
	
	public static void printnum()
	{
		for(int i=1;i<11;i++)
		{
			System.out.println(i*2);
		}
	}
	
	public static void readexcel() throws Exception
	{
				
		FileInputStream fis = new FileInputStream("C:\\TestData\\learnexcel.xlsx");
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		XSSFSheet sh = wb.getSheet("data");
		
		int nr = sh.getPhysicalNumberOfRows();  //10
		
		for(int i=0; i<nr; i++)  //i=0, 0<10
		{
			XSSFRow row = sh.getRow(i);  //
			
			int nc = row.getPhysicalNumberOfCells(); 
			
			for(int j=0; j<nc; j++)
			{
				XSSFCell col = row.getCell(j);
				
				if(col.getCellType()==CellType.STRING)
				{
					System.out.print(col.getStringCellValue() + "     ");
				}
				
				else if(col.getCellType()==CellType.NUMERIC)
				{
					System.out.print(col.getNumericCellValue() + "       ");
					col.getDateCellValue();
					col.getBooleanCellValue();
				}
				
			}
			
			System.out.println();
			
		}
		
		/*
		XSSFRow row1 = sh.getRow(0);
		
		XSSFCell col11 = row1.getCell(0);
		System.out.println(col11.getStringCellValue());
		
		XSSFCell col12 = row1.getCell(1);
		System.out.println(col12.getStringCellValue());
		
		XSSFRow row2 = sh.getRow(1);
		
		XSSFCell col21 = row2.getCell(0);
		System.out.println(col21.getStringCellValue());
		
		XSSFCell col22 = row2.getCell(1);
		System.out.println(col22.getNumericCellValue());
		*/
	}
		
	
	
	public static void main(String[] args) throws Exception {
		printnum();
	}
	
}
