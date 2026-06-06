package tests;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

import pages.LoginPage;

public class AboutPageTest {
	@Test
	public void openSauce() throws InterruptedException {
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
		
		driver.findElement(By.id("react-burger-menu-btn")).click();
		Thread.sleep(2000);
		
		driver.findElement(By.id("about_sidebar_link")).click();
		
		JavascriptExecutor jse = (JavascriptExecutor)driver;
		
		jse.executeScript("window.scrollBy(0,1500)");
		Thread.sleep(2000);

		jse.executeScript("window.scrollBy(0,1500)");
	    Thread.sleep(2000);

	    // Scroll to bottom
	    jse.executeScript("window.scrollTo(0, document.body.scrollHeight)");
		Thread.sleep(3000);

		 // Scroll to top
		jse.executeScript("window.scrollTo(0,0)");
		Thread.sleep(3000);
		
		System.out.println("About page explored successfully");
		driver.quit();
	}

}
