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



public class PreBilling 
{
	WebDriver driver;
	WebDriverWait wait;
	WebElement select;

    // Correct constructor
    public PreBilling(WebDriver driver) 
    {
    
        this.driver = driver;
   	    this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }
	public void clickpre() throws InterruptedException 
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		Wait.stabilizeUI(driver);
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[2]"))));
		Wait.waitForUiToStabilize(driver, select);
		new Actions(driver).moveToElement(select).pause(Duration.ofMillis(500)).click().perform();
	
	}
	
	public void practicename() throws InterruptedException
	{
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@class='MuiButtonBase-root MuiIconButton-root MuiIconButton-sizeMedium MuiAutocomplete-popupIndicator css-15ep634'])[1]"))));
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
		  Wait.stabilizeUI(driver);
		  wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		  wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='hospital']")))).click();
		
		 
		List<WebElement> opts = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@role='option']")));
		
		for (WebElement o : opts) {
			System.out.println(o.getText());

		}
		select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Growth')]")));
		Wait.stabilizeUI(driver);
		select.click();

	}
	public void datefrom()
	{	
	    driver.findElement(By.xpath("//input[@name='fromDate']")).clear();
	}
	public void search() throws InterruptedException
	{
		select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Search')]")));
		Wait.stabilizeUI(driver);
		Wait.javascriptexecutor(driver, select);
		  
	}
}
