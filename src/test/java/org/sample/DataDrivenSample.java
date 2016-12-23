package org.sample;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDrivenSample {

	public static void main(String[] args) throws IOException {

		File file = new File("C:\\Users\\sss55\\OneDrive\\Java Selenium\\FRAMEWORK\\Book1.xlsx");

		FileInputStream input = new FileInputStream(file);

		Workbook book = new XSSFWorkbook(input);

		Sheet sheet = book.createSheet("List");

		Row row = sheet.createRow(5);

		System.out.println();

		Cell cell = row.createCell(4);

		cell.setCellValue("Shawn");

		FileOutputStream out = new FileOutputStream(file);

		book.write(out);

	}

}
