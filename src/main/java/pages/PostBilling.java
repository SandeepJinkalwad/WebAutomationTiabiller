package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.Wait;



public class PostBilling 
{
	WebDriver driver;
	WebDriverWait wait;
	WebElement select;


	public PostBilling (WebDriver driver) 
	{
		
		this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	public void clickpost()
	{
	
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
	Wait.stabilizeUI(driver);
	select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[3]"))));
	new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
   
	}
	
	public void practicename() 
	{

	   select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[10]")));
	   Wait.waitForUiToStabilize(driver,select);
	   select.click();
	
		
			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'Balance')]"))));
			select.click();
			
	}
	
	public void serviceLocation() 
	{
		
          wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
  	      Wait.stabilizeUI(driver);
  	   
		  select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='hospital']")));
		  new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();


			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Growth')]"))).click();
		
	}
	
	public void datefrom()
	{
		
	 driver.findElement(By.xpath("//input[@name='fromDate']")).clear();
	}
	public void search() throws InterruptedException
	{
		
		 select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Search')]")));
		 Wait.stabilizeUI(driver);
		 select.click();	
	  
	}
}


