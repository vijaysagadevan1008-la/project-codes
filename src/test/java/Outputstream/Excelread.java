package Outputstream;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;

import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;

public class Excelread {
	
	public static void main(String[] args) throws Throwable {
		File a = new File("C:\\Users\\DELL\\Desktop\\SAKTHI\\Java\\Excel\\target\\Book1.xlsx");
        FileOutputStream a1 = new FileOutputStream(a);
        HSSFWorkbook book = new HSSFWorkbook();
        HSSFSheet Sheet = book.createSheet("Data");
//        HSSFRow row = Sheet.createRow(0);
//        HSSFCell cell = row.createCell(0);
//        cell.setCellValue("Vimal");
//        book.write(a);
        
        List<String> list = new ArrayList<String>();
        list.add("vijay");
        list.add("vimal");
        list.add("surya");
        list.add("balaji");
        
        
        
        for(int i=0;i<list.size();i++) { 
        	HSSFRow row = Sheet.createRow(i);
            HSSFCell cell = row.createCell(i);
            cell.setCellValue(list.get(i));

        }
        
        book.write(a1);
        
        
	    
	 FileInputStream a2 = new FileInputStream(a);
	 HSSFWorkbook book1 = new HSSFWorkbook(a2);
	    HSSFSheet sheet1 = book1.getSheet("Data");
	    HSSFRow row1 = sheet1.getRow(1);
	    HSSFCell cell1 = row1.getCell(1);
	    String Value1 = cell1.getStringCellValue();
	    System.out.println(Value1);
	
	}
	}
