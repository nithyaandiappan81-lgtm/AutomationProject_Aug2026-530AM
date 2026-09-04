package filehandlingexcel;

import java.io.FileInputStream;
import java.text.SimpleDateFormat;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;


public class FileHandling_Excel 
{

	public static void read_excel_data() throws Exception
	{
		
		//print number from 1-10
		/*
		for(int i=1; i<11; i++)
		{
			System.out.println(i);
		}
		*/
		
		FileInputStream fis = new FileInputStream("./target/userdata.xlsx");
		
		XSSFWorkbook wb = new XSSFWorkbook(fis);
		
		XSSFSheet sh1 = wb.getSheet("register");
		
		int nr = sh1.getPhysicalNumberOfRows();  //nr=6
		
		for(int i=0; i<nr; i++) //i=0
		{
			XSSFRow row = sh1.getRow(i); //i=0 , i=1, i=2, i=5
			
			int nc = row.getPhysicalNumberOfCells(); //nc=2
			
			for(int j=0; j<nc; j++) //j=0, j=1
			{
				XSSFCell col = row.getCell(j);
				
				if(col.getCellType() == CellType.STRING)
				{
					System.out.print(col.getStringCellValue() + "      ");
				}
				
				else if(col.getCellType() == CellType.BOOLEAN)
				{
					System.out.print(col.getBooleanCellValue() + "      ");
				}
				
				else if(col.getCellType() == CellType.NUMERIC)
				{
					
					if(DateUtil.isCellDateFormatted(col))
					{
						SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
						System.out.println(sdf.format(col.getDateCellValue()));
					}
					
					else
					{
						System.out.print(col.getNumericCellValue() + "      ");
					}
					
					
				}
				
				
			}
			
			System.out.println();
			
		}
		
		/*
		//first row
		
		XSSFRow row1 = sh1.getRow(0);  
		
		XSSFCell col1 = row1.getCell(0); //first column
		System.out.print(col1.getStringCellValue() + "      ");
		
		XSSFCell col2 = row1.getCell(1); //second column
		System.out.print(col2.getStringCellValue());
		
		
		System.out.println();
		
		//second row
		
				XSSFRow row2 = sh1.getRow(1);  
				
				XSSFCell col21 = row2.getCell(0); //first column
				System.out.print(col21.getStringCellValue() + "      ");
				
				XSSFCell col22 = row2.getCell(1); //second column
				System.out.print(col22.getDateCellValue());
		*/		
				
		
	}
	
	public static void main(String[] args) throws Exception {
		
		read_excel_data();
	}
	
}
