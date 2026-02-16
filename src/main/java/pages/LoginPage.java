package pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;



public class LoginPage 
{

	WebDriver driver;
	WebDriverWait wait;
	 By username = By.id("username");
	    By password = By.id("password");
	    By loginBtn = By.xpath("//button[@type='submit']");
  
    public LoginPage(WebDriver driver)
    {
    
        this.driver = driver;
       wait = new WebDriverWait(driver,Duration.ofSeconds(10));
    }
    public void enterUsername(String user) {
    	 wait.until(ExpectedConditions.visibilityOfElementLocated(username)).sendKeys(user);
    }

    public void enterPassword(String pass) {
    	 wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
    }

    public void clickLogin() {
    	  wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();
    }

    public void login(String user, String pass) {
        enterUsername(user);
        enterPassword(pass);
        clickLogin();
    }

    public boolean isDashboardDisplayed() {
        return driver.getTitle().contains("Dashboard");
    }
}
    
    
   
