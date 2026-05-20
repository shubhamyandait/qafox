package base;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {

	public static WebDriver driver;
	public Logger logger;
	
	@BeforeClass(groups= {"Master","Sanity","Regression"})
	@Parameters({"os","browser"})
	public void setup(String os, String br) throws IOException {
		
		logger=LogManager.getLogger(this.getClass());


		switch(br){
		case "chrome":
			// ✅ Chrome Options
			ChromeOptions options = new ChromeOptions();

			// Disable password popup
			Map<String, Object> prefs = new HashMap<>();
			prefs.put("credentials_enable_service", false);
			prefs.put("profile.password_manager_enabled", false);

			options.setExperimentalOption("prefs", prefs);

			// Optional (recommended)
			options.addArguments("--disable-notifications");
			options.addArguments("--incognito");
			driver=new ChromeDriver(options); 
		break;
		case "firefox":driver=new FirefoxDriver(); break;
		case "edge":driver=new EdgeDriver(); break;
		default : System.out.println("Invalid Browser"); return;
		}
		
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get(getPropertyData("URL"));
	}
	
	@AfterClass(groups= {"Master","Sanity","Regression"})
	public void tearDown() {
		driver.quit();
		
	}
	
	public String randomString() {
		return RandomStringUtils.randomAlphabetic(5);
	}
	
	public String randomNumeric() {
		return RandomStringUtils.randomNumeric(10);
	}
	
	public String randomAlphaNumeric() {
		return RandomStringUtils.randomAlphanumeric(8);
	}

	public String getPropertyData(String key) throws IOException {
		
//		FileInputStream file=new FileInputStream("F:\\Automation Testing\\qafox\\src\\test\\resources\\config.properties");
	
		String path = System.getProperty("user.dir") + "/src/test/resources/config.properties";
		FileInputStream file=new FileInputStream(path);
		
		Properties p=new Properties();
		p.load(file);
		return p.getProperty(key);
	}
	
	public String captureScreenShot(String TCName) throws IOException {
		
		String timeStamp=new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		String destpath=System.getProperty("user.dir")+"\\screenshots\\"+TCName+"_"+timeStamp+".jpg";
		//File dets=new File("F:\\Automation Testing\\qafox\\screenshots\\"+TCName+"_"+timeStamp+".jpg");
		File dest=new File(destpath);
		FileHandler.copy(src, dest);
		return destpath; //because using this path we attach the screen shots with report
	}
	
}
