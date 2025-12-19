package codeveritas.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import codeveritas.abstractcomponents.AbstractComponent;

public class LandingPage extends AbstractComponent {

	WebDriver driver;

	public LandingPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(id = "user-name")
	WebElement userName;

	@FindBy(name = "password")
	WebElement password;

	@FindBy(className = "submit-button")
	WebElement loginBtn;

	public void loginWithUser(String user, String pass) {
		userName.sendKeys(user);
		password.sendKeys(pass);
		loginBtn.click();
	}

	// This method is for launching website url
	public void launchWebsite() {
		driver.get("https://www.saucedemo.com/");
	}

}

/*
 * driver.findElement(By.id("user-name")).sendKeys("standard_user");
 * driver.findElement(By.name("password")).sendKeys("secret_sauce");
 * driver.findElement(By.className("submit-button")).click();
 */