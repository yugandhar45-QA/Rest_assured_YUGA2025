package utilities;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

public class excel_utility {

    private Workbook workbook;
    private Sheet sheet;

    public excel_utility(String excelPath, String sheetName) throws IOException {
        FileInputStream fis = new FileInputStream(new File(excelPath));
        workbook = new XSSFWorkbook(fis);
        sheet = workbook.getSheet(sheetName);
    }

    public int getRowCount() {
        return sheet.getLastRowNum();
    }

    public int getCellCount() {
        return sheet.getRow(0).getLastCellNum();
    }

    public String getCellData(int rowNum, int colNum) {
        DataFormatter formatter = new DataFormatter();
        return formatter.formatCellValue(sheet.getRow(rowNum).getCell(colNum));
    }

    public Object[][] getAllData() {

        int rows = getRowCount();
        int cols = getCellCount();

        Object[][] data = new Object[rows][cols];

        for (int i = 1; i <= rows; i++) {
            for (int j = 0; j < cols; j++) {
                data[i - 1][j] = getCellData(i, j);
            }
        }
        return data;
    }

    public String[] getUsernames() {

        int rows = getRowCount();
        String[] usernames = new String[rows];

        for (int i = 1; i <= rows; i++) {
            usernames[i - 1] = getCellData(i, 3); // Username column
        }
        return usernames;
    }

    public void closeExcel() throws IOException {
        workbook.close();
    }
}
