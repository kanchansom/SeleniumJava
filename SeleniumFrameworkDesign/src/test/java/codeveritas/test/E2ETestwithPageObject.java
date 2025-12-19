package codeveritas.test;

import java.io.IOException;
import java.time.Duration;

import org.testng.Assert;
import org.testng.annotations.Test;

import codeveritas.TestComponents.BaseTest;
import codeveritas.pageobjects.CartPage;
import codeveritas.pageobjects.CheckOutPage;
import codeveritas.pageobjects.LandingPage;
import codeveritas.pageobjects.ProductCatlogue;

public class E2ETestwithPageObject extends BaseTest {

	// public static void main(String[] args) throws InterruptedException {

	@Test
	public void e2eTest1() throws IOException {

		/*
		 * System.setProperty("webdriver.chrome.driver",
		 * "D:/chromedriver/chromedriver.exe"); ChromeOptions options = new
		 * ChromeOptions(); options.addArguments("--incognito"); WebDriver driver = new
		 * ChromeDriver(options);
		 */

		LandingPage login = launchApplication();

		// WebDriver driver = initialiseBrowser();
		// LandingPage login = new LandingPage(driver);

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		// driver.get("https://www.saucedemo.com/");
		// login.launchWebsite();

		/*
		 * String userName1 = getData("username"); String passwd1 = getData("password");
		 * System.out.println("Login with Username1 and Password1");
		 * login.loginWithUser(userName1, passwd1);
		 */
		String userName = getData("username");
		String passwd = getData("password");

		System.out.println("Login with Username and Password");

		login.loginWithUser(userName, passwd);

		System.out.println("Navigated to Product catlogue page and added 3 products to cart");
		System.out.println("Navigated to Product catalogue page and added products to cart");

		ProductCatlogue productCat = new ProductCatlogue(driver);

		String productNo1 = getData("product1");
		String productNo2 = getData("product2");
		String productNo3 = getData("product3");

		productCat.addTocartProductwithXpath(productNo1);
		productCat.addTocartProductwithXpath(productNo2);
		productCat.addTocartProductwithXpath(productNo3);

		/*
		 * ProductCatlogue productCat = new ProductCatlogue(driver);
		 * productCat.addTocartProductwithXpath("Sauce Labs Backpack");
		 * productCat.addTocartProductwithXpath("Sauce Labs Bike Light");
		 * productCat.addTocartProductwithXpath("Sauce Labs Bolt T-Shirt");
		 */

		System.out.println("Going inside cart now");
		System.out.println("Navigated to cart listing page and removed one product from cart");
		System.out.println("Validate the added product");
		productCat.clickOnCart();

		System.out.println("Clicking on cart page");
		CartPage cart = new CartPage(driver);

		cart.removeFromCartwithXpath("Sauce Labs Bolt T-Shirt");
		cart.clickOncheckout();

		System.out.println("Entering user information on checkout page");
		CheckOutPage chkOutpage = new CheckOutPage(driver);
		chkOutpage.fillCheckoutinfo("ABC", "DEF", "1234");
		chkOutpage.clickOnContinueButton();
		chkOutpage.clickOnFinishButton();
		String actualMsg = chkOutpage.getConfirmationMessage();
		// Assert.assertTrue(actualMsg.equals("Thank you for order!"), "expected not
		// matching" +actualMsg);
		Assert.assertTrue(actualMsg.equals("Thank you for your order!"), "Passing expected not matching" + actualMsg);
		System.out.println("Actual and expected have matched");
	}
@Test 
	public void e2eTest2() throws IOException {
	
	LandingPage login = launchApplication();
		String userName2 = getData("username2");
		String passwd2 = getData("password2");

		System.out.println("Login with Username2 and Password2");

		login.loginWithUser(userName2, passwd2);


	}
}
