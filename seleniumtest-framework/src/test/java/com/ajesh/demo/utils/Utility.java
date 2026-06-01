package com.ajesh.demo.utils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class Utility {
	
	
	public static String fetchDataFromExcel(String sheetName ,int rowNo,int columnNo)
	{
		String path = "A:\\Book1.xlsx";
		String value = "";
		
		try {
			FileInputStream file = new FileInputStream(path);
			try {
				 value = WorkbookFactory.create(file).getSheet(sheetName).getRow(rowNo).getCell(columnNo).getStringCellValue();
			} catch (EncryptedDocumentException | IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return value;
	}

}
