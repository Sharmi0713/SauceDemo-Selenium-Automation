package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	    WebDriver driver;

	    public LoginPage(WebDriver driver) {
	        this.driver = driver;
	    }

	    public void login() {

	        driver.findElement(By.name("user-name")).sendKeys("standard_user");

	        driver.findElement(By.name("password")).sendKeys("secret_sauce");

	        driver.findElement(By.id("login-button")).click();
	    }

}
