package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.Test;

import pages.LoginPage;

public class CardBadgeTest {
	@Test
	public void cartBadgeValidationTest() throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");

		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com");
		
		System.out.println("Test case executed");
		
        Thread.sleep(2000);
		
        LoginPage lp = new LoginPage(driver);
        lp.login();
        
	        Thread.sleep(2000);

	    // Add product
	    driver.findElement(By.id("add-to-cart-sauce-labs-backpack")).click();

	    Thread.sleep(1000);
	    driver.findElement(By.id("add-to-cart-sauce-labs-bolt-t-shirt")).click();
        Thread.sleep(1000);
        driver.findElement(By.id("add-to-cart-sauce-labs-fleece-jacket")).click();
        Thread.sleep(1000);
        
	    // Get cart count
	    String count = driver.findElement(By.className("shopping_cart_badge")).getText();

	    System.out.println("Cart Count: " + count);

	    // Validation
	    Assert.assertEquals(count, "3");
	    driver.quit();
	}
}
