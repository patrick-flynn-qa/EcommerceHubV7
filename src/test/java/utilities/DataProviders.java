package utilities;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviders {

    @DataProvider(name = "LoginData")
    public Object[][] getLoginData() throws IOException {

        String path = "./testData/EcommerceHubDataSheet.xlsx";
        ExcelUtility xl = new ExcelUtility(path);

        int totalRows = xl.getRowCount("Sheet1");
        int totalCols = xl.getColCount("Sheet1");

        Object[][] data = new Object[totalRows][totalCols];

        for (int r = 1; r <= totalRows; r++) {
            for (int c = 0; c < totalCols; c++) {
                data[r - 1][c] = xl.getCellData("Sheet1", r, c);
            }
        }
        return data;
    }
}