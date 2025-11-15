package resouce;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class extentReportTestNG {
	
	public static ExtentReports getreportObject() {
		String path=System.getProperty("user.dir")+"//reports//index.html";
		ExtentSparkReporter report=new ExtentSparkReporter(path);
		report.config().setReportName("Web Automtion result");
		report.config().setDocumentTitle("Test result");
		
		ExtentReports extent= new ExtentReports(); 
		extent.attachReporter(report);
		extent.setSystemInfo("Tester", "Sanjum");
		
		return extent;
	}

}
