package tests;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class LoginTest {
	@Test
	public void openSauce() throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");

		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(10));
		driver.get("https://www.saucedemo.com");
		
		System.out.println("Title: "+ driver.getTitle());
		Thread.sleep(2000);
		
		driver.findElement(By.name("user-name")).sendKeys("standard_user");
		Thread.sleep(1000);
		
		driver.findElement(By.name("password")).sendKeys("secret_sauce");
		Thread.sleep(1000);
		
		driver.findElement(By.id("login-button")).click();
		Thread.sleep(3000);
		
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("#menu_button_container")));
		Thread.sleep(1000);
		
		driver.findElement(By.id("react-burger-menu-btn")).click();
		Thread.sleep(3000);

		wait.until(ExpectedConditions.elementToBeClickable(By.id("logout_sidebar_link")));
		driver.quit();
	}
	
//	@Test
//	public void validTest()
	

}
