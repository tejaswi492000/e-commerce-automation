package utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

// The TestResultListener class implements ITestListener to log test results and export them to an Excel file.
public class TestResultListener implements ITestListener {

    // List to store test results in a string array format: [Test Name, Status, Comments]
    private final List<String[]> testResults = new ArrayList<>();

    // Logs successful test results
    @Override
    public void onTestSuccess(ITestResult result) {
        testResults.add(new String[]{result.getName(), "Success", "Executed without issues"});
    }

    // Logs failed test results
    @Override
    public void onTestFailure(ITestResult result) {
        testResults.add(new String[]{result.getName(), "Failed", "Encountered an error"});
    }

    // Logs skipped test results
    @Override
    public void onTestSkipped(ITestResult result) {
        testResults.add(new String[]{result.getName(), "Skipped", "Test was skipped"});
    }

    // Called when all tests in the suite finish; writes results to an Excel file
    @Override
    public void onFinish(ITestContext context) {
        writeResultsToExcel();
    }

    // Method to write all stored test results to an Excel file
    private void writeResultsToExcel() {
        // Create a new Excel workbook and a sheet named "Test Results"
        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Test Results");

        // Define column headers for the Excel sheet
        String[] columns = {"Test Case", "Status", "Comments"};

        // Create header row and populate with column names
        Row headerRow = sheet.createRow(0);
        for (int i = 0; i < columns.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(columns[i]);
        }

        // Populate the Excel sheet with each test result
        int rowNum = 1;
        for (String[] result : testResults) {
            Row row = sheet.createRow(rowNum++);
            for (int i = 0; i < result.length; i++) {
                row.createCell(i).setCellValue(result[i]);
            }
        }

        // Auto-resize columns based on content for readability
        for (int i = 0; i < columns.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Write the Excel workbook to a file named "TestResults.xlsx"
        try (FileOutputStream fileOut = new FileOutputStream("TestResults.xlsx")) {
            workbook.write(fileOut);
            System.out.println("Test results written to TestResults.xlsx");
        } catch (IOException e) {
            e.printStackTrace();
        } finally {
            // Close the workbook to release resources
            try {
                workbook.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
