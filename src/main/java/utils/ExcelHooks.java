package utils;

import io.cucumber.java.Before;
import java.io.IOException;
import java.util.*;

public class ExcelHooks {

    @Before
    public void readExcelData() throws IOException {
        String filePath = "src/test/resources/TestData/TestData.xlsx";
        String sheetName = "Sheet1";

        Object[][] excelData = Excel_Utility.getExcelData(filePath, sheetName);
        List<Map<String, String>> cucumberData = new ArrayList<>();

        for (Object[] row : excelData) {
            Map<String, String> map = new HashMap<>();
            map.put("FullName", row[0].toString());
            map.put("Email", row[1].toString());
            map.put("CurrentAddress", row[2].toString());
            map.put("PermanentAddress", row[3].toString());
            cucumberData.add(map);
        }

        SharedData.setUserData(cucumberData);
    }
}

