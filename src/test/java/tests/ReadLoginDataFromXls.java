package tests;

import com.aventstack.extentreports.Status;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.Test;
import utils.BaseTest;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

// Class for reading the data from Excel file which extends BaseTest Functionality
public class ReadLoginDataFromXls extends BaseTest {
    Properties properties = new Properties();

    // Test for the reading the data from Excel file
    @Test
    public void ReadLogin() throws IOException {
        FileInputStream configFile = new FileInputStream("src/main/resources/config.properties");
        properties.load(configFile);
        String excelFilePath = (properties.getProperty("file_name_xl"));

        try {
            // Create a FileInputStream to read the Excel file
            FileInputStream fis = new FileInputStream(new File(excelFilePath));

            // Create a Workbook instance for XLSX file
            Workbook workbook = new XSSFWorkbook(fis);

            // Get the first sheet from the workbook
            Sheet sheet = workbook.getSheetAt(0);

            // Iterate through each row of the sheet
            for (Row row : sheet) {
                // Skip the header row
                if (row.getRowNum() == 0) {
                    continue;
                }

                // Get the username and password from each row
                String username = row.getCell(0).getStringCellValue();
                String password = row.getCell(1).getStringCellValue();

                // Print the username and password
                System.out.println("Username: " + username + " | Password: " + password);
            }

            // extent report for successful test
            extentTest = extent.createTest("Successful Test");
            extentTest.log(Status.PASS,"Read Login Data Test SuccessFul");

            // Close the workbook and input stream
            workbook.close();
            fis.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    public static void main(String[] args) throws IOException {
        ReadLoginDataFromXls r = new ReadLoginDataFromXls();
        r.ReadLogin();
    }
}


