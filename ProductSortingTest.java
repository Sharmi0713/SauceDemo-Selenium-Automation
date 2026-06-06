package tests;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import pages.LoginPage;

public class ProductSortingTest {
	@Test
	public void allSortingOptionsTest() throws InterruptedException {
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

	        new Select(driver.findElement(By.className("product_sort_container"))).selectByVisibleText("Name (A to Z)");

	        Thread.sleep(2000);

	        new Select(driver.findElement(By.className("product_sort_container"))).selectByVisibleText("Name (Z to A)");

	        Thread.sleep(2000);

	        new Select(driver.findElement(By.className("product_sort_container"))).selectByVisibleText("Price (low to high)");

	        Thread.sleep(2000);

	        new Select(driver.findElement(By.className("product_sort_container"))).selectByVisibleText("Price (high to low)");

	        Thread.sleep(2000);
	    }
	
}
