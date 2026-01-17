package genericUtility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;

import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.xssf.usermodel.*;
import org.testng.annotations.DataProvider;

public class ExcelUtility {

    @DataProvider(name = "reddif")  
    public Object[][] getData() throws Throwable {
    	Object[][] ob=ExcelUtility.getExcelData("red");
    	return ob;
    }
    public static Object[][] getExcelData(String sheetName) throws Throwable {

        FileInputStream fis = new FileInputStream("./TestData/reddif.xlsx");
        XSSFWorkbook wb = new XSSFWorkbook(fis);
        XSSFSheet sheet = wb.getSheet(sheetName);

        int lastRow = sheet.getLastRowNum(); // row count excluding header
        int lastCell = sheet.getRow(0).getLastCellNum(); // number of columns

        Object[][] data = new Object[lastRow][lastCell];

        for (int i = 0; i < lastRow; i++) {

            XSSFRow row = sheet.getRow(i + 1);

            for (int j = 0; j < lastCell; j++) {

                XSSFCell cell = row.getCell(j);

                if (cell == null) {
                    data[i][j] = "";
                    continue;
                }

                CellType type = cell.getCellType();

                switch (type) {

                    case STRING:
                        data[i][j] = cell.getStringCellValue();
                        break;

                    case NUMERIC:
                        data[i][j] = String.valueOf(cell.getNumericCellValue());
                        break;

                    case BOOLEAN:
                        data[i][j] = cell.getBooleanCellValue();
                        break;

                    default:
                        data[i][j] = "";
                }
            }
        }

        wb.close();
        return data;
    }
    
    public String readExcelFile(String SheetName) throws Throwable {
    	
    	FileInputStream fis=new FileInputStream("./TestData/reddif.xlsx");
    	XSSFWorkbook wb=new XSSFWorkbook(fis);
    	XSSFSheet sheet=wb.getSheet(SheetName);
    	XSSFRow row=sheet.getRow(1);
    	XSSFCell cell=row.getCell(1);
    	String value = cell.getStringCellValue();
    	wb.close();
        fis.close();

    return value;
    }
}
