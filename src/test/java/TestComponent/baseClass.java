package TestComponent;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;

import PageObjectclass.LandingPage;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public class baseClass {
	public WebDriver driver;
	public LandingPage LandingPag;

	public WebDriver initializedDriver() throws IOException {

		Properties pro = new Properties();
		FileInputStream file = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/java/resouce/GlobalData.properties");
		pro.load(file);
		String browserName = pro.getProperty("browser");

		if (browserName.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browserName.equalsIgnoreCase("firefox")) {
			driver = new FirefoxDriver();
		} else if (browserName.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		}

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(2000));
		driver.manage().window().maximize();
		return driver;

	}

	public List<HashMap<String, String>> GetJsonDataToMap(String filePath) throws IOException {
		// read json to string
		String JsonContant = FileUtils.readFileToString(new File(filePath), StandardCharsets.UTF_8);

//	String to HashMap  Jackson databind add dependency into POM <!-- https://mvnrepository.com/artifact/tools.jackson.core/jackson-databind -->

		ObjectMapper mapper = new ObjectMapper();
		List<HashMap<String, String>> data = mapper.readValue(JsonContant,
				new TypeReference<List<HashMap<String, String>>>() {
				});

		return data;
	}

	public String GetScreenshotAs(String testNameCase, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(System.getProperty("user.dir") + "//reports//" + testNameCase + ".png");
		FileUtils.copyFile(source, dest);
		return System.getProperty("user.dir") + "//reports//" + testNameCase + ".png";
	}

	@BeforeMethod(alwaysRun = true)
	public LandingPage launchApplication() throws IOException {
		driver = initializedDriver();

		LandingPag = new LandingPage(driver);

		LandingPag.goToUrl();
		return LandingPag;
	}

	@AfterMethod(alwaysRun = true)
	public void tearDown() {
		driver.close();
	}

}
