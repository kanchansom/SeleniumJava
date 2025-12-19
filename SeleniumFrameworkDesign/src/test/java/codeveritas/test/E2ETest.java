package codeveritas.test;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class E2ETest {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver", "D:/chromedriver/chromedriver.exe");
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--incognito");
        WebDriver driver = new ChromeDriver(options);
        
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
//		System.setProperty("webdriver.edge.driver", "/Users/rodeshmukh/Documents/msedgedriver");
		
		
		//WebDriver driver = new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		//Thread.sleep(5000);
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		driver.findElement(By.className("submit-button")).click();
		System.out.println("Login action completed next add to cart");
		
		driver.findElement(By.cssSelector("button#add-to-cart-sauce-labs-backpack")).click();
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bike-light']")).click();
		driver.findElement(By.xpath("//button[@id='add-to-cart-sauce-labs-bolt-t-shirt']")).click();
		System.out.println("Going inside cart now");
		
		driver.findElement(By.id("shopping_cart_container")).click();
		driver.findElement(By.id("remove-sauce-labs-bike-light")).click(); //removes item from cart
		driver.findElement(By.id("checkout")).click();
		driver.findElement(By.id("first-name")).sendKeys("ABC");
		driver.findElement(By.id("last-name")).sendKeys("DEF");
		driver.findElement(By.id("postal-code")).sendKeys("1234");
		
		Thread.sleep(5);
		
	}

}
