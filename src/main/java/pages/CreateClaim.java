package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.ReMethods;
import utils.Wait;


public class CreateClaim {
	public WebDriver driver;
    WebElement select;
	WebDriverWait wait;
	public CreateClaim(WebDriver driver) 
	{
		
		this.driver = driver;
		 this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
	}
	
	public  void clickclaim() throws InterruptedException 
			{
		
	
		wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
		Wait.stabilizeUI(driver);
		select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//div//button[@type='button'])[1]"))));
		 Wait.waitForUiToStabilize(driver, select);
		new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
	
		Thread.sleep(1000);
		
			}

	public  void practicename() 
	{
		
		 wait.until(ExpectedConditions.invisibilityOfElementLocated(
		            By.cssSelector(".MuiBackdrop-root")
		    ));

		wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//input[@name='practiceName']")))).click();
		
		//UiStability.waitForUiToStabilize(driver, select);
			//	select.click();
		

			List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
			
			for (WebElement o : opts) {
				System.out.println(o.getText());
			}
			
			select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("//li[contains(.,'Balance')]"))));

			select.click();
			
			}

	public void serviceLocation() 
	{
		 wait.until(ExpectedConditions.invisibilityOfElementLocated(
		            By.cssSelector(".MuiBackdrop-root")
		    ));

		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='hospitalName']"))).sendKeys("Growth");
		List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
		for (WebElement o : opts) {
			System.out.println(o.getText());

		}
		wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Growth')]"))).click();
		
		

	}

	public void patientname()
	{
	
	    select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='patientName']")));
		//WebElement patient=driver.findElement(By.xpath("//input[@name='patientName']"));
	    Wait.stabilizeUI(driver);
		select.sendKeys("Dhorey");
		//WaitUtils.javascriptexecutor(driver,select);

		List<WebElement> opts = wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("//*[@role='option']")));
		
		for (WebElement o : opts) {
				  Wait.javascriptexecutor(driver, o); // ✅ JS selects the printed value
					System.out.println("" + o);
					break;			
		}
	}
	

	public void doctorname() 
	{
		
			select = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//input[@name='doctorName']")));
			select.sendKeys("Jay");
		//driver.findElement(By.xpath("//input[@name='doctorName']")).sendKeys("jay");
		List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
		for (WebElement o : opts) {
			System.out.println(o.getText());
		}
		select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'jay')]")));
		Wait.stabilizeUI(driver);
		select.click();
		}

public void datefrom()
{
	
 driver.findElement(By.xpath("//input[@name='fromDate']")).clear();
 
}
public void search()
{
	
	Wait.stabilizeUI(driver);
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Search')]"))).click();

	//WebElement search=driver.findElement(By.xpath("//button[contains(text(),'Search')]"));
	// WaitUtils.waitForElementVisible(driver,search, 100);
//	WaitUtils.javascriptexecutor(driver, select);
	
  
}
public void viewall() 
{

	select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'All')]")));
	Wait.stabilizeUI(driver);
//WebElement dropdownBtn = driver.findElement(By.xpath("//button[contains(text(),'All')]"));
Wait.javascriptexecutor(driver, select);
//WaitUtils.waitForElementVisible(driver, select, 100);

}

public void addclaim() throws InterruptedException
{

	//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	// Hover to open the dropdown
	WebElement parent = wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//div[@class='MuiPaper-root MuiPaper-elevation MuiPaper-rounded MuiPaper-elevation3 css-vuzb25']")));

	Actions actions = new Actions(driver);
	actions.moveToElement(parent).perform();

	// Wait for MUI popper to appear
	wait.until(ExpectedConditions.visibilityOfElementLocated(
	        By.xpath("//ul//li//button[contains(text(),'Add Claim')]")));

	// Locate the button
	WebElement childButton = driver.findElement(
	        By.xpath("//button[contains(text(),'Add Claim')]"));
                     
	// JS Click – most reliable for MUI
	
	Wait.javascriptexecutor(driver, childButton);
	
	}

public void EditBasicDetails() throws InterruptedException
{

	   By editButtonLocator = By.xpath("//*[contains(text(),'Edit')]");
	  //  WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
	    
	    int attempts = 0;
	    while (attempts < 3) {
	        try {
	            // Wait until element is visible and clickable
	            WebElement editButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//*[contains(text(),'Edit')]")));
	            
	            // Scroll into view
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", editButton);
	            Thread.sleep(3000); // small pause
	            
	            try {
	                // Try normal click first
	               Wait.jsClick(driver, editButtonLocator);
	            } catch (Exception e) {
	                // If normal click fails, use JS click
	                Wait.javascriptexecutor(driver, editButton);
	            }
	            
	            System.out.println("Biller Clikced Edit button");
	            break; // exit loop if successful
	        } catch (Exception e) {
	            System.out.println("Attempt " + (attempts + 1) + " failed. Retrying...");
	            attempts++;
	            try { Thread.sleep(500); } catch (InterruptedException ie) { }
	        }
	    }
	    
	    if (attempts == 3) {
	        throw new RuntimeException("Failed to click Edit button after 3 attempts.");
	    }
	  
	   
	    Thread.sleep(3000);
}




public void priadd() throws InterruptedException
{
	
	select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[contains(text(),'Primary Address')]")));
	Wait.javascriptexecutor(driver, select);
	Thread.sleep(3000);
	
}
public void Insurance() throws InterruptedException
{
	
	select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'Insurance')])[1]")));
	Wait.stabilizeUI(driver);
	//WebElement ins=driver.findElement(By.xpath("(//button[contains(text(),'Insurance')])[1]"));
	Wait.javascriptexecutor(driver, select);
	
	select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Subscriber Details')]")));
	Wait.stabilizeUI(driver);
	//WebElement SBdetails=driver.findElement(By.xpath("//button[contains(text(),'Subscriber Details')]"));
	Wait.javascriptexecutor(driver, select);
	
	select= wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Subscriber Address')]")));
	Wait.stabilizeUI(driver);
	//WebElement SBAdd=driver.findElement(By.xpath("//button[contains(text(),'Subscriber Address')]"));
	Wait.javascriptexecutor(driver, select);
	
}

//public void Gurdetails()
//{
//	By add=By.xpath("//*[contains(text(),'Guarantor Details')]");
//	WaitUtils.safeClick(driver,add );
//}
public void savedetail()
{
	
	By add=By.xpath("//*[contains(text(),'Save')]");
	Wait.safeClick(driver,add );
	
}

public void reimbursement() throws InterruptedException
{
	
	By ins = By.xpath("//*[contains(text(),'Reimbursement')]");
	   
	    
	    int attempts = 0;
	    while (attempts < 4) {
	        try {
	            // Wait until element is visible and clickable
	            WebElement reimb = wait.until(ExpectedConditions.elementToBeClickable(ins));
	            
	            // Scroll into view
	            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", reimb);
	            Thread.sleep(3000); // small pause
	            
	            try {
	                // Try normal click first
	               Wait.safeClick(driver, ins);
	            } catch (Exception e) {
	                // If normal click fails, use JS click
	                Wait.javascriptexecutor(driver, reimb);
	            }
	            
	           // System.out.println("Biller Clicked Reimbursement button .");
	            break; // exit loop if successful
	        } catch (Exception e) {
	            System.out.println("Attempt " + (attempts + 1) + " failed. Retrying...");
	            attempts++;
	            try { Thread.sleep(500); } catch (InterruptedException ie) { }
	        }
	    }
	    
	    if (attempts == 3) {
	        throw new RuntimeException("Failed to click Reimbursement button after 3 attempts.");
	    }
	    Thread.sleep(3000);
	
	  
}

public void primins()
{
	
	WebElement insurance=driver.findElement(By.xpath("//input[@class='PrivateSwitchBase-input css-1m9pwf3']"));
	Wait.javascriptexecutor(driver, insurance);
	
}
public void chargecapture()  {
	
	WebElement cap = driver.findElement(By.xpath("//*[contains(text(),'Charge Capture')]"));
    Wait.javascriptexecutor(driver, cap);
  
}
public void LOS1()
{
	
	
	Actions act = new Actions(driver);
//	WebElement ps=driver.findElement(By.xpath("(//div[contains(@class,'MuiInputBase-root')]//input[@class='MuiSelect-nativeInput css-1k3x8v3'])[2]"));
//	   ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);",ps);
//	WaitUtils.javascriptexecutor(driver, ps);
	
	WebElement pos = driver.findElement(By.xpath("(//div[@id='mui-component-select-placeOfService'])[1]"));
	Wait.stabilizeUI(driver);
	pos.click();
	ReMethods.selectDropdownByIndex(driver,4); 
	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement pro = driver.findElement(By.xpath("(//div//button[@type='button'])[23]"));
	Wait.stabilizeUI(driver);
	Wait.javascriptexecutor(driver, pro);
	//pro.click();
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//input[@type='text'])[20]"))).sendKeys("9300");
	wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[33]"))).click();
	select = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[contains(text(),'93000')])[1]")));

	Wait.javascriptexecutor(driver, select);

	act.sendKeys(Keys.ESCAPE).perform();
	
	WebElement addcharge = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//input[@name='unitCharge'])[1]")));
	Wait.stabilizeUI(driver);
	addcharge.sendKeys("120");
	
	}

public void selectaction()
{
	
WebElement dropdownBtn = driver.findElement(By.xpath("(//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall css-1vtw7ve'])[7]"));
dropdownBtn.click();	
//WaitUtils.javascriptexecutor(driver, dropdownBtn);
//
List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
for (WebElement o : opts) {
	System.out.println(o.getText());
}
String choose = "E-submit to primary"; // pick one from printed list

for (WebElement opt : opts) {
	if (opt.getText().trim().equals(choose)) {
		Wait.javascriptexecutor(driver, opt); // ✅ JS selects the printed value
		System.out.println("🔥 Biller Selected → " + choose);
		break;
	}
}

}
public void save() throws InterruptedException
{
	
   WebElement savebtn = driver.findElement(By.xpath("//button[contains(text(),'Save')]"));
   Wait.javascriptexecutor(driver, savebtn);
  
   wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Yes')]"))).click();

}

}


