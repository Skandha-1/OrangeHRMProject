package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.Date;

public class ExcelUtils {

    private static final String FILE_PATH = "C://Users//DELL//eclipse-workspace//OrangeHRM_exercise//ExcelExcelReport.csv";
    private static Workbook workbook;
    private static Sheet sheet;
    private static int rowCount = 0;

    static {
        workbook = new XSSFWorkbook();
        sheet = workbook.createSheet("Test Results");

        Row header = sheet.createRow(rowCount++);
        header.createCell(0).setCellValue("Test Name");
        header.createCell(1).setCellValue("Status");
        header.createCell(2).setCellValue("Timestamp");
    }

    public static void writeResult(String testName, String status) {
        Row row = sheet.createRow(rowCount++);
        row.createCell(0).setCellValue(testName);
        row.createCell(1).setCellValue(status);
        row.createCell(2).setCellValue(new Date().toString());

        try (FileOutputStream fos = new FileOutputStream(FILE_PATH)) {
            workbook.write(fos);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static void closeWorkbook() {
        try {
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

