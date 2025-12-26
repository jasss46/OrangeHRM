package ExtentReporter;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.ViewName;

import java.awt.*;
import java.io.File;
import java.io.IOException;

public class ExtentReport {

    private static ExtentReports extent;
    public static ExtentTest test;

    private ExtentReport() {}

    // Initialize Extent Report
    public static ExtentReports initReports() {

        if (extent == null) {
            try {
                ExtentSparkReporter reporter =
                        new ExtentSparkReporter("src/test/java/TestReport/report.html")
                                .viewConfigurer()
                                .viewOrder()
                                .as(new ViewName[]{
                                        ViewName.DASHBOARD,
                                        ViewName.TEST,
                                        ViewName.CATEGORY,
                                        ViewName.EXCEPTION,
                                        ViewName.LOG,
                                        ViewName.AUTHOR
                                }).apply();

                reporter.loadXMLConfig(new File("ExtentConfig.xml"));
                reporter.config().setReportName("Orange HRM");

                extent = new ExtentReports();
                extent.attachReporter(reporter);

            } catch (Exception e) {
                throw new RuntimeException("Failed to initialize Extent Report", e);
            }
        }
        return extent;
    }

    // Create test and RETURN it (IMPORTANT FIX)
    public static ExtentTest createTest(String testCaseName) {

        if (extent == null) {
            initReports();
        }

        test = extent.createTest(testCaseName);
        return test;
    }

    // Flush report
    public static void flushReports() {
        try {
            if (extent != null) {
                extent.flush();
                Desktop.getDesktop()
                        .browse(new File("src/test/java/TestReport/report.html").toURI());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
