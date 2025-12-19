package codeveritas.TestComponents;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;

import codeveritas.pageobjects.LandingPage;

public class BaseTest {

	public WebDriver driver;

	public WebDriver initialiseBrowser() throws IOException {

		String browserName = getData("browser");

		if (browserName.equals("chrome")) {
			System.setProperty("webdriver.chrome.driver", "D:/chromedriver/chromedriver.exe");

			// Use this code when you
			// want to run test
			// on parallel mode/machines which does'nt have selenium or other setup.If some
			// company does'nt auto update the browser in
			// that case we can use above method to make browser and driver compatible

			ChromeOptions options = new ChromeOptions();
			options.addArguments("--incognito");
			driver = new ChromeDriver(options);

			driver.manage().window().maximize();

		} else if (browserName.equals("edge")) {
			// WebDriverManager.edgedriver().setup();
			// driver = new EdgeDriver();

		} else if (browserName.equals("firefox")) {
			// WebDriverManager.firefoxdriver().setup();
			// driver = new FirefoxDriver();
		}

		return driver;
	}

	public LandingPage launchApplication() throws IOException {
		driver = initialiseBrowser();// Starts the browser
		LandingPage landingP = new LandingPage(driver);
		landingP.launchWebsite();
		return landingP;

	}

	public String getData(String propertyName) throws IOException {
		Properties props = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "\\src\\main\\java\\codeveritas\\resources\\GlobalData.properties");
		props.load(fis);
		String propertyValue = props.getProperty(propertyName);
		return propertyValue;

	}

	public String getScreenshot(String testCaseName, WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		String filepath = System.getProperty("user.dir") + "//reports//" + testCaseName + ".png";
		File file = new File(filepath);
		FileUtils.copyFile(source, file);
		return filepath;

	}

	@AfterMethod
	public void tearDown() {
		System.out.println("in teardown method to close the browser");
		driver.quit();
	}

}