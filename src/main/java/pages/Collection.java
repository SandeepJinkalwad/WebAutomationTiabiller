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

public class Collection 
{
	WebDriver driver;
	WebDriverWait wait;
	WebElement select;
	
			 public Collection(WebDriver driver) 
			    {
			        this.driver = driver;
			        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			    }
			 
	public void clickcol()
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		Wait.stabilizeUI(driver);
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button']//a)[5]"))));
		new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//		.click();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[2]"))).click();
	
		Wait.javascriptexecutor(driver, select);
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
	public void patientname()
	{
	
	    select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='patientName']")));
		//WebElement patient=driver.findElement(By.xpath("//input[@name='patientName']"));
	    Wait.stabilizeUI(driver);
		select.sendKeys("Deepak");
		//WaitUtils.javascriptexecutor(driver,select);

		List<WebElement> opts = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@role='option']")));
		
		for (WebElement o : opts) {
				  Wait.javascriptexecutor(driver, o); // ✅ JS selects the printed value
					System.out.println("" + o);
					break;			
		}
	}
	public void payortype()
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='MuiAutocomplete-endAdornment css-mxlkbn']//following::button[3]"))));
		 Wait.waitForUiToStabilize(driver,select);
		 select.click();
	
		
				
			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'Patient')]"))));
			select.click();
	}
	public void paymenttype()
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='MuiAutocomplete-endAdornment css-mxlkbn']//following::button[4]"))));
		// Wait.waitForUiToStabilize(driver,select);
		 select.click();
	

			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'All')]"))));
			Wait.waitForUiToStabilize(driver,select);
			select.click();
	}
	public void paymenfrom()
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='paymentFrom']"))));
		//Wait.waitForUiToStabilize(driver,select);
		 select.clear();
	}
	
	public void paymentmethod()
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//div[@class='MuiAutocomplete-endAdornment css-mxlkbn']//following::button[7]"))));
		 Wait.waitForUiToStabilize(driver,select);
		 select.click();
	
			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'Cash')]"))));
			select.click();
	}
	public void searchBtn()
	{
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		Wait.stabilizeUI(driver);
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'Search')]"))));
		new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//		.click();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[2]"))).click();
	
		Wait.javascriptexecutor(driver, select);
	}
	
	public void AllBtn()
	{
		
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		Wait.stabilizeUI(driver);
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//button[contains(text(),'All')]"))));
		new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//		.click();
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[2]"))).click();
	
		Wait.javascriptexecutor(driver, select);
	}
	
	public void clickviewBtn()
	{

			//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

			// Hover to open the dropdown
			WebElement parent = wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 css-vuzb25']//following::tr[1]")));

			Actions actions = new Actions(driver);
			actions.moveToElement(parent).perform();

			// Wait for MUI popper to appear
			wait.until(ExpectedConditions.visibilityOfElementLocated(
			        By.xpath("//ul//li//button[contains(text(),'View')]")));

			// Locate the button
			WebElement childButton = driver.findElement(
			        By.xpath("//button[contains(text(),'View')]"));
		                     
			// JS Click – most reliable for MUI
			
			Wait.javascriptexecutor(driver, childButton);
			
			}
	}

