package com.blazedemo.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

public class ExtentManager {
    private static ExtentReports extent;
    public static ExtentReports getInstance() {

        if (extent == null) {

            String projectPath = System.getProperty("user.dir");
            String reportsDir = projectPath + File.separator + "Reports";
            new File(reportsDir).mkdirs();
            String timeStamp = new SimpleDateFormat("dd_MM_yyyy_HH_mm_ss")
                    .format(new Date());

            String reportPath = reportsDir + File.separator
                    + "MyDetailedReport_" + timeStamp + ".html";

            ExtentSparkReporter reporter =
                    new ExtentSparkReporter(reportPath);

            reporter.config().setReportName("BlazeDemo Automation Report");
            reporter.config().setDocumentTitle("Automation Execution Report");

            extent = new ExtentReports();
            extent.attachReporter(reporter);
            extent.setSystemInfo("Project", "BlazeDemo Automation");
            extent.setSystemInfo("Tester", "Monika");
            extent.setSystemInfo("Browser", "Chrome");
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));

            System.out.println("Report generated at: " + reportPath);
        }
        return extent;
    }
}

