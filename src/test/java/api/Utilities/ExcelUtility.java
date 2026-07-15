package api.Utilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	
	public static FileInputStream fi;
	public static FileOutputStream fo;
	public static XSSFWorkbook wb;
	public static XSSFSheet ws;
	public static XSSFRow row;
	public static XSSFCell cell;
	public static XSSFCellStyle style;

	public static int getRowCount(String xlfile,String xlsheet ) throws IOException {
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		int rowcount=ws.getLastRowNum();
		
		wb.close();
		fi.close();
		return rowcount;	
	}
	
	public static int getCellCount(String xlfile,String xlsheet,int rownum) throws IOException {
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rownum);
		int CellCount=row.getLastCellNum();
		
		wb.close();
		fi.close();
		return CellCount;
		
	}
	
	public static String getCellData(String xlfile,String xlsheet, int rownum,int cellnum) throws IOException {
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rownum);
		cell=row.getCell(cellnum);
		
		String data;
		try {
			//data=cell.toString();
			DataFormatter Formatter =new DataFormatter();
			data=Formatter.formatCellValue(cell);//return the formated value of cell as a string format 
		}catch(Exception e) {
			data=" ";
		}
		wb.close();
		fi.close();
		return data;
	
	}
	
	
	
	public static void setCellData(String xlfile,String xlsheet,int rownum,int cellnum,String data) throws IOException {
		//reading and writing the data
		
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rownum);
		
		//create a cell
		cell=row.createCell(cellnum);
		cell.setCellValue(data);
		 fo=new FileOutputStream(xlfile);
		 
		 wb.write(fo);//write the data
		 wb.close();
		 fi.close();
		 fo.close();
	}
	
	
	public static void filGreenColor(String xlfile,String xlsheet,int rownum,int cellnum) throws IOException {
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(xlsheet);
		row=ws.getRow(rownum);
		cell=row.getCell(cellnum);
		
		style=wb.createCellStyle();
		style.setFillBackgroundColor(IndexedColors.GREEN.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		fo=new FileOutputStream(xlfile);
		
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
				
	
	}
	
	
	public static void fillRedColor(String xlfile,String Xlsheet,int rownum,int cellnum) throws IOException {
		fi=new FileInputStream(xlfile);
		wb=new XSSFWorkbook(fi);
		ws=wb.getSheet(Xlsheet);
		row=ws.getRow(rownum);
		cell=row.getCell(cellnum);
		
		style=wb.createCellStyle();
		style.setFillBackgroundColor(IndexedColors.RED.getIndex());
		style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
		
		cell.setCellStyle(style);
		fo=new FileOutputStream(xlfile);
		
		wb.write(fo);
		wb.close();
		fi.close();
		fo.close();
		
		
  }
}
