package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import pages.LoginPage;

public class CheckoutTest {
	@Test
	public void ordersauce() throws InterruptedException {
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
        
        driver.findElement(By.id("item_4_title_link")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("add-to-cart")).click();
		Thread.sleep(2000);
        
        driver.findElement(By.className("shopping_cart_link")).click();
    	Thread.sleep(2000);

    	driver.findElement(By.id("checkout")).click();
    	Thread.sleep(2000);

    	driver.findElement(By.id("first-name")).sendKeys("Sharmila");
    	driver.findElement(By.id("last-name")).sendKeys("A");
    	driver.findElement(By.id("postal-code")).sendKeys("635001");
    	Thread.sleep(2000);

    	driver.findElement(By.id("continue")).click();
    	Thread.sleep(2000);

    	driver.findElement(By.id("finish")).click();
    	Thread.sleep(1000);
    	driver.quit();
	}
		
}
