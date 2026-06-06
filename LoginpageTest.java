package tests;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import pages.LoginPage;

public class LoginpageTest {
	WebDriver driver;
	
	@BeforeClass
	public void beforeTestClass() {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");

		driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
	}	
	
	@BeforeMethod
	public void beforeTestMethod() {
			driver.get("https://www.saucedemo.com");
	}	
	
	@AfterMethod
	public void afterTestMethod() throws InterruptedException {
		Thread.sleep(3000);
		System.out.println("Title: "+ driver.getTitle());
		System.out.println("Test case executed.");
	}
	
	@AfterClass
	public void afterTestClass() {
		driver.quit();
	}	
		
	@Test
	public void validTest() throws InterruptedException {
		LoginPage lp = new LoginPage(driver);
        lp.login();
		Thread.sleep(2000);
		
		driver.findElement(By.id("react-burger-menu-btn")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.id("logout_sidebar_link")).click();
	}
	
	@Test
	public void invalidTest() throws InterruptedException {
		Thread.sleep(2000);
		
		driver.findElement(By.name("user-name")).sendKeys("sauce_user");
		Thread.sleep(1000);
		
		driver.findElement(By.name("password")).sendKeys("standard_sauce");
		Thread.sleep(1000);
		
		driver.findElement(By.id("login-button")).click();
		
		driver.findElement(By.id("react-burger-menu-btn")).click();
		
		driver.findElement(By.id("logout_sidebar_link")).click();
		driver.quit();
	}

}
