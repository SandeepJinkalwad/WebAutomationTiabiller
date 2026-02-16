package pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import utils.Wait;


public class ERA 
{
	WebDriver driver;
	WebDriverWait wait;
	WebElement select;
	
			 public ERA(WebDriver driver) 
			    {
			        this.driver = driver;
			        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
			    }
				public void clickERA()
				{
		
	
					wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
					Wait.stabilizeUI(driver);
					select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button']//a)[4]"))));
					new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
//					.click();
					//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[2]"))).click();
				
					Wait.javascriptexecutor(driver, select);
				
				}
				
				public void practicename() 
				{
					
			
					wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
					Wait.stabilizeUI(driver);
					select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[12]"))));
					 Wait.waitForUiToStabilize(driver,select);
					select.click();
					//select.click();
					
						List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
						for (WebElement o : opts) 
						{
							System.out.println(o.getText());
						}

						wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Original')]"))).click();
						
				}
						
				public void RSince()
				{
					
					wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
					Wait.stabilizeUI(driver);
					WebElement parent = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='MuiInputBase-root MuiOutlinedInput-root MuiInputBase-colorPrimary MuiInputBase-formControl MuiInputBase-sizeSmall MuiInputBase-adornedEnd css-2bw2bj']")));
					new Actions(driver).moveToElement(parent).perform();
					WebElement child=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@type='button'])[13]"))));
					new Actions(driver).moveToElement(child).pause(Duration.ofMillis(100)).click().perform();
					
			
				}
				
				public void status()
				{
					
						wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
						Wait.stabilizeUI(driver);
						select=wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("(//button[@type='button'])[15]")));
						Wait.waitForUiToStabilize(driver, select);
						select.click();
						
							List<WebElement> opts = driver.findElements(By.xpath("//*[@role='option']"));
							
							for (WebElement o : opts) {
								System.out.println(o.getText());
							}
							Wait.stabilizeUI(driver);
							wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//li[contains(.,'Partially')]"))).click();
						
							
				}
		
              public void searchbtn() throws InterruptedException
            {
            	 
	                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
	                Wait.stabilizeUI(driver);
	                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'Search')]"))).click();
	             
	              
              }
              public void nextpage()
              {
            	 
	                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
	                Wait.stabilizeUI(driver);
	                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//div[@class='pagi-number']//following::button[1]"))).click();
	                
              }
              
              public void clickdetailsBtn()
              {
            	  
            			 
      	                wait.until(ExpectedConditions.invisibilityOfElementLocated(By.className("MuiBackdrop-root")));
      	                Wait.stabilizeUI(driver);
      	                select=wait.until(ExpectedConditions.refreshed(ExpectedConditions.elementToBeClickable(By.xpath("(//button[@title='Details'])[5]"))));
      	              new Actions(driver).moveToElement(select).pause(Duration.ofMillis(100)).click().perform();
      	               
              }
              public void clickviewBtn()
              {
            	 
	                Wait.stabilizeUI(driver);
	                wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[contains(text(),'View')]"))).click();
	               // WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	                String parentWindow=driver.getWindowHandle();
	                wait.until(driver -> driver.getWindowHandles().size() > 1);

	                for (String window : driver.getWindowHandles()) {
	                    if (!window.equals(parentWindow)) {
	                        driver.switchTo().window(window);
	                        driver.close();
	                       
	                    }
	                }
	                driver.switchTo().window(parentWindow);
              }
              
              public void verifyERAbalance()
              {
            	
            	  driver.switchTo().defaultContent();

            	    By unpostAmt = By.xpath("(//td//span[contains(@class,'col-ellpsis')])[64]");
            	    By eraBalance = By.xpath("(//input[contains(@class,'Mui-disabled')])[12]");

            	    wait.until(ExpectedConditions.visibilityOfElementLocated(unpostAmt));
            	    wait.until(ExpectedConditions.visibilityOfElementLocated(eraBalance));

            	    String tableValue = driver.findElement(unpostAmt).getText().trim();
            	    String inputValue = driver.findElement(eraBalance).getAttribute("value").trim();

            	    String cleanTable = tableValue.replaceAll("[^0-9.]", "");
            	    String cleanInput = inputValue.replaceAll("[^0-9.]", "");

            	    double tableAmount = Double.parseDouble(cleanTable);
            	    double inputAmount = Double.parseDouble(cleanInput);

            	    Assert.assertEquals( tableAmount,inputAmount, 0.01, "ERA Balance mismatch (input=" + inputAmount + ", table=" + tableAmount + ")");
            	}
              
              
              public void paidvalue()
              {
            	  
                    Wait.stabilizeUI(driver);
            	  By paidInput = By.name("paid");
            	 By paidCell  = By.xpath("//tr[@class='MuiTableRow-root pre-transaction css-1q2fxan']//following::td[2]");
            	//  By paidCell  = By.xpath("//tr[@class='MuiTableRow-root css-1q2fxan']//following::td[12]");
            	
            	  String inputValue = wait.until(d -> {
            		    String val = d.findElement(paidInput).getAttribute("value");
            		    return (val != null && !val.isEmpty()) ? val : null;
            		});
            		// 2️⃣ Wait until table cell text is rendered
            		wait.until(ExpectedConditions.visibilityOfElementLocated(paidCell));
            		String tableValue = driver.findElement(paidCell).getText().trim();
            		// 3️⃣ Compare & Assert
                     if (tableValue.equals(inputValue)) {
                    	    System.out.println("ASSERT PASSED: Input and table values match");
                    	} else {
                    	    Assert.fail("ASSERT FAILED: input=" + inputValue + ", table=" + tableValue);
                    	}
                    
              }
              @SuppressWarnings("unlikely-arg-type")
			public void adjvalue()
              {
            	  
            	  By paidInput = By.name("adj_amount");
            	  By paidInput2 = By.name("second_adj_amount");
            	 By ADJCell  = By.xpath("//tr[@class='MuiTableRow-root pre-transaction css-1q2fxan']//following::td[7]");
            	//By ADJCell=By.xpath("//tr[@class='MuiTableRow-root css-1q2fxan']//following::td[19]");
            	  String inputValue = wait.until(d -> {
            		    String val = d.findElement(paidInput).getAttribute("value");
            		    return (val != null && !val.isEmpty()) ? val : null;
            		});
            	  String inputValue2 = wait.until(d -> {
          		    String val = d.findElement(paidInput2).getAttribute("value");
          		    return (val != null && !val.isEmpty()) ? val : null;
          		});
            	// Convert to double
            	  double conadj = Double.parseDouble(inputValue);
            	  double secadj  = Double.parseDouble(inputValue2);
            	  // Sum
            	  double total = conadj + secadj;
            		// 2️⃣ Wait until table cell text is rendered
            		wait.until(ExpectedConditions.visibilityOfElementLocated(ADJCell));
            		String tableValue = driver.findElement(ADJCell).getText().trim();
            		double adjus = Double.parseDouble(tableValue);
            		// 3️⃣ Compare & Assert
            		Assert.assertEquals(adjus,total,0.01,"Mismatch: calculated=" + total + ", table=" + adjus);
                     
              }
            public void patientrespon()
            {
          	 
          	  By PR1 = By.name("deductible_total");
          	  By PR2 = By.name("coinsurance_total");
          	  By PR3 = By.name("copay_total");
          	  By PRCell  = By.xpath("//tr[@class='MuiTableRow-root pre-transaction css-1q2fxan']//following::td[14]");
          	
          	  String inputValue1 = wait.until(d -> {
          		    String val = d.findElement(PR1).getAttribute("value");
          		    return (val != null && !val.isEmpty()) ? val : null;
          		});
          	  String inputValue2 = wait.until(d -> {
        		    String val = d.findElement(PR2).getAttribute("value");
        		    return (val != null && !val.isEmpty()) ? val : null;
        		});
          	 String inputValue3 = wait.until(d -> {
     		    String val = d.findElement(PR3).getAttribute("value");
     		    return (val != null && !val.isEmpty()) ? val : null;
     		});
          	// Convert to double
          	  double deduc = Double.parseDouble(inputValue1);
          	  double coins  = Double.parseDouble(inputValue2);
          	  double copay  = Double.parseDouble(inputValue3);
          	  // Sum
          	  double total = deduc + coins + copay;
          		// 2️⃣ Wait until table cell text is rendered
          		wait.until(ExpectedConditions.visibilityOfElementLocated(PRCell));
          		String tableValue = driver.findElement(PRCell).getText().trim();
          		double PR = Double.parseDouble(tableValue);
          		// 3️⃣ Compare & Assert
          		Assert.assertEquals(PR,total,0.01,"Mismatch: calculated=" + total + ", table=" + PR);
                
            }
}
