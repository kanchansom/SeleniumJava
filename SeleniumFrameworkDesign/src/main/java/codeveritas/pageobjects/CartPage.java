package codeveritas.pageobjects;



import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import codeveritas.abstractcomponents.AbstractComponent;

public class CartPage extends AbstractComponent {

	WebDriver driver;

	public CartPage(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}
	
	@FindBy(id="checkout")
	WebElement checkOutButton;
	
	private String removeButton1 = "//div[text()='XXXX']/../..//button[contains(@id,'remove')]";
	
	
	public void removeFromCartwithXpath(String removeProductName) {

	driver.findElement(By.xpath(removeButton1.replace("XXXX", removeProductName))).click();

}
//This method is for clicking checkOutButton
	public void clickOncheckout() {
		checkOutButton.click();
		
	}
	
	
}

