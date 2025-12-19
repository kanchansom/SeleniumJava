package codeveritas.pageobjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import codeveritas.abstractcomponents.AbstractComponent;

public class CheckOutPage extends AbstractComponent {

	WebDriver driver;

	public CheckOutPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "first-name")
	WebElement firstName;

	@FindBy(id = "last-name")
	WebElement lastName;

	@FindBy(id = "postal-code")
	WebElement postalCode;

	@FindBy(id = "continue")
	WebElement continueButton;

	@FindBy(xpath = "//button[@name='finish']")
	WebElement finishButton;
	
	@FindBy(xpath = "//div[@id='checkout_complete_container']/h2")
	WebElement confirmationMsg;
	
	@FindBy(id = "back-to-products")
	WebElement backButtonClick;
	

	public void fillCheckoutinfo(String first_name, String last_name, String postal_code) {

		firstName.sendKeys(first_name);
		lastName.sendKeys(last_name);
		postalCode.sendKeys(postal_code);
	}

	public void clickOnContinueButton() {
		continueButton.click();
	}

	public void clickOnFinishButton() {
		finishButton.click();
	}
	
	public String getConfirmationMessage() {
	String conMsg =	confirmationMsg.getText();
	return conMsg;
	
	}
	public void clickOnBackButton() {
	backButtonClick.click();	
	}
}

