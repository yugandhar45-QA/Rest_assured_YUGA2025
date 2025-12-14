package utilities;

import org.testng.annotations.DataProvider;
import utilities.excel_utility;

import java.io.IOException;

public class DataProviders {

    private static final String EXCEL_PATH =
            System.getProperty("user.dir")
                    + "/src/test/test_data/User_Test_Data.xlsx";

    @DataProvider(name = "Data")
    public Object[][] getAllUserData() throws IOException {

        excel_utility excel =
                new excel_utility(EXCEL_PATH, "Users");

        Object[][] testData = excel.getAllData();

        return testData;
    }


    @DataProvider(name = "UserNames")
    public Object[][] getUserNames() throws IOException {

        excel_utility excel =
                new excel_utility(EXCEL_PATH, "Users");

        String[] usernames = excel.getUsernames();
        Object[][] data = new Object[usernames.length][1];

        for (int i = 0; i < usernames.length; i++) {
            data[i][0] = usernames[i];
        }
        return data;
    }
}
