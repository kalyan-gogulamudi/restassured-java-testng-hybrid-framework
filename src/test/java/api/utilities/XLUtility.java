package api.utilities;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class XLUtility {

	public FileInputStream fi;
	public FileOutputStream fo;
	public XSSFWorkbook workbook;
	public XSSFSheet sheet;
	public XSSFRow row;
	public XSSFCell cell;
	public CellStyle style;   
	String path;
	
	public XLUtility(String path)
	{
		this.path=path;
	}
		
	public int getRowCount(String sheetName) throws IOException 
	{
		fi=new FileInputStream(path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
		int rowcount=sheet.getLastRowNum();
		workbook.close();
		fi.close();
		return rowcount;		
	}
	

	public int getCellCount(String sheetName,int rownum) throws IOException
	{
		fi=new FileInputStream(path);
		workbook=new XSSFWorkbook(fi);
		sheet=workbook.getSheet(sheetName);
		row=sheet.getRow(rownum);
		int cellcount=row.getLastCellNum();
		workbook.close();
		fi.close();
		return cellcount;
	}
	
	
	public String getCellData(String sheetName,int rownum,int colnum) throws IOException
	{
		try (FileInputStream input=new FileInputStream(path);
			 XSSFWorkbook workbookToRead=new XSSFWorkbook(input))
		{
			sheet=workbookToRead.getSheet(sheetName);
			if(sheet==null)
				return "";

			row=sheet.getRow(rownum);
			if(row==null)
				return "";

			cell=row.getCell(colnum);
			if(cell==null)
				return "";

			return new DataFormatter().formatCellValue(cell);
		}
	}
	
	public void setCellData(String sheetName,int rownum,int colnum,String data) throws IOException
	{
		File xlfile=new File(path);
		if (!xlfile.exists())
		{
		workbook=new XSSFWorkbook();
				try (FileOutputStream output=new FileOutputStream(path))
				{
					workbook.write(output);
				}
				workbook.close();
		}

		try (FileInputStream input=new FileInputStream(path);
				 XSSFWorkbook workbookToUpdate=new XSSFWorkbook(input))
		{
				sheet=workbookToUpdate.getSheet(sheetName);
				if(sheet==null)
					sheet=workbookToUpdate.createSheet(sheetName);

				row=sheet.getRow(rownum);
				if(row==null)
					row=sheet.createRow(rownum);

				cell=row.getCell(colnum);
				if(cell==null)
					cell=row.createCell(colnum);
				cell.setCellValue(data);

				try (FileOutputStream output=new FileOutputStream(path))
				{
					workbookToUpdate.write(output);
				}
		}
	}
	
	
	public void fillGreenColor(String sheetName,int rownum,int colnum) throws IOException
	{
		try (FileInputStream input=new FileInputStream(path);
			 XSSFWorkbook workbookToUpdate=new XSSFWorkbook(input))
		{
			sheet=workbookToUpdate.getSheet(sheetName);
			if(sheet==null)
				return;

			row=sheet.getRow(rownum);
			if(row==null)
				return;

			cell=row.getCell(colnum);
			if(cell==null)
				cell=row.createCell(colnum);

			style=workbookToUpdate.createCellStyle();
			style.setFillForegroundColor(IndexedColors.GREEN.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			cell.setCellStyle(style);

			try (FileOutputStream output=new FileOutputStream(path))
			{
				workbookToUpdate.write(output);
			}
		}
	}
	
	
	public void fillRedColor(String sheetName,int rownum,int colnum) throws IOException
	{
		try (FileInputStream input=new FileInputStream(path);
			 XSSFWorkbook workbookToUpdate=new XSSFWorkbook(input))
		{
			sheet=workbookToUpdate.getSheet(sheetName);
			if(sheet==null)
				return;

			row=sheet.getRow(rownum);
			if(row==null)
				return;

			cell=row.getCell(colnum);
			if(cell==null)
				cell=row.createCell(colnum);

			style=workbookToUpdate.createCellStyle();
			style.setFillForegroundColor(IndexedColors.RED.getIndex());
			style.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			cell.setCellStyle(style);

			try (FileOutputStream output=new FileOutputStream(path))
			{
				workbookToUpdate.write(output);
			}
		}
	}
	
}
