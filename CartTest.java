package tests;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class CartTest {
	@Test
	public void openCart() throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");

		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com");
		
		System.out.println("Test case executed");
		
        Thread.sleep(2000);
		
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		Thread.sleep(1000);
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		Thread.sleep(1000);
		
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("item_4_title_link")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.id("add-to-cart")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.className("shopping_cart_container")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("continue-shopping")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("remove-sauce-labs-backpack")).click();
		Thread.sleep(1000);
		
		driver.findElement(By.linkText("Sauce Labs Bolt T-Shirt")).click();
		Thread.sleep(1000);
		driver.findElement(By.id("add-to-cart")).click();
		Thread.sleep(1000);
		driver.quit();
	    
	}

}
