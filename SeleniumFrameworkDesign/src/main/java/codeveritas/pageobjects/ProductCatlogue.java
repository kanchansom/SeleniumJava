package codeveritas.pageobjects;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import codeveritas.abstractcomponents.AbstractComponent;

public class ProductCatlogue extends AbstractComponent {

	WebDriver driver;

	public ProductCatlogue(WebDriver driver) {
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);

	}

	@FindBy(id = "shopping_cart_container")
	WebElement shoppingCart;

	private String addtoCrtProductname = "//div[text()='XXX']/../../..//button[text()='Add to cart']";

	
	public void addTocartProductwithXpath(String productName) {

		driver.findElement(By.xpath(addtoCrtProductname.replace("XXX", productName))).click();

	}

	public void clickOnCart () {
		shoppingCart.click();

	}

}
