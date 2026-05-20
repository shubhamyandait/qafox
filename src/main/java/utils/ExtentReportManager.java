package utils;

import java.awt.Desktop;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

import org.testng.ITestListener;
import org.testng.ITestContext;
import org.testng.ITestResult;


import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.BaseClass;  

public class ExtentReportManager implements ITestListener {

	ExtentSparkReporter sparkReporter;
	ExtentReports extent;
	ExtentTest test;
	String repName;
	String reportPath;
	public void onStart(ITestContext testContext) {
		
		SimpleDateFormat df=new SimpleDateFormat("yyyy.MM.dd.HH.mm.ss"); //date format
		Date dt=new Date();   //current date
		String currentdatetimestamp = df.format(dt); //current date time stamp 
		
		repName="Test-Report-"+ currentdatetimestamp + ".html";
		
		reportPath= System.getProperty("user.dir")+"\\reports\\"+repName;
		
//		reportPath = System.getProperty("user.dir")
//		        + File.separator + "reports"
//		        + File.separator + repName;
		
		

		sparkReporter = new ExtentSparkReporter(reportPath); //specify the location of report
		
		sparkReporter.config().setDocumentTitle("QaFox Automation Report"); //title of report
		sparkReporter.config().setReportName("QaFox Functional Testing");  //name of report
		sparkReporter.config().setTheme(Theme.STANDARD);  //set the theme of report (DARK/STANDARD)
	
		extent=new ExtentReports();
		extent.attachReporter(sparkReporter);
		extent.setSystemInfo("Application", "QaFox");
		extent.setSystemInfo("Module", "opencart");
		extent.setSystemInfo("sub module", "Customers");
		extent.setSystemInfo("User", System.getProperty("user.name"));
		extent.setSystemInfo("Environment", "QA");
		
		String os=testContext.getCurrentXmlTest().getParameter("os");
		extent.setSystemInfo("oPerating System",os);
		String browser=testContext.getCurrentXmlTest().getParameter("browser");
		extent.setSystemInfo("Browser",browser);
		
		List<String> includeGroups=testContext.getCurrentXmlTest().getIncludedGroups();
		if(!includeGroups.isEmpty()) {
			extent.setSystemInfo("Groups", includeGroups.toString());
		}
		
	}
	
	public void onTestSuccess(ITestResult result) {	
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.PASS, result.getName()+" got successfully executed");
	}
	
	public void onTestFailure(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName());
		test.assignCategory(result.getMethod().getGroups());
		test.log(Status.FAIL, result.getName()+" got failed");
		test.log(Status.INFO, result.getThrowable().getMessage());
		
		try {
			String imgpath=new BaseClass().captureScreenShot(result.getName());
			test.addScreenCaptureFromPath(imgpath);
		}catch(IOException e1) {
			e1.printStackTrace();
		}
	}
	
	public void onTestSkipped(ITestResult result) {
		test = extent.createTest(result.getTestClass().getName()); //create the test name(testclass name)
		test.assignCategory(result.getMethod().getGroups()); // attach the group of test method
		test.log(Status.SKIP, result.getName()+" got skipped"); // print the testcase result with message
		test.log(Status.INFO, result.getThrowable().getMessage()); //extra info about the testcase
	}
	
	public void onFinish(ITestContext testContext) {
		extent.flush();
		
		//String pathOfExtentReport="F:\\Automation Testing\\qafox\\reports\\"+repName;
		//String pathOfExtentReport=System.getProperty("user.dir")+"\\reports\\"+repName; //path of extent report
		File extentReport = new File(reportPath);
		
		try {
			Desktop.getDesktop().browse(extentReport.toURI()); //automatically open the report after execution 
		}catch(Exception e) {
			e.printStackTrace();
		}
	}
	
	
}
