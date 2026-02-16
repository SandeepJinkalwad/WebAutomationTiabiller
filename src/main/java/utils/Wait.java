package utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.StaleElementReferenceException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Wait 
{
	public static void waitForUiToStabilize(
            WebDriver driver,
            WebElement element // can be null
    ) {

    	new WebDriverWait(driver, Duration.ofSeconds(10))
        .until(d -> (Boolean)
            ((JavascriptExecutor) d).executeScript("""
                const blockers = document.querySelectorAll(
                  '.MuiBackdrop-root, div[role="presentation"]');

                if (blockers.length === 0) return true;

                return [...blockers].every(b => {
                    const s = getComputedStyle(b);
                    return s.display === 'none'
                        || s.visibility === 'hidden'
                        || s.opacity === '0'
                        || s.pointerEvents === 'none';
                });
            """)
        );
}
	 public static  void javascriptexecutor(WebDriver driver,WebElement element)
	    {
	    	
	    	JavascriptExecutor js = (JavascriptExecutor) driver;

	    	js.executeScript("arguments[0].scrollIntoView(true);", element);
	    	  js.executeScript("arguments[0].click();", element);
		
	    }
	 public static void stabilizeUI(WebDriver driver) 
	    {
	        JavascriptExecutor js = (JavascriptExecutor) driver;

	        try {
	            new WebDriverWait(driver, Duration.ofSeconds(5))
	                .until(d -> {
	                    js.executeScript("""
	                        document.querySelectorAll(
	                          '.MuiBackdrop-root
	                        )
	                    """);
	                    
	                    return true;
	                });
	        } catch (Exception e) {
	            // safe ignore – UI already stable
	        }
	    }
	 public static  void jsClick(WebDriver driver,By locator)
	    {

	        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

	        WebElement element = wait.until(
	                ExpectedConditions.presenceOfElementLocated(locator)
	        );

	        JavascriptExecutor js = (JavascriptExecutor) driver;
	        js.executeScript("arguments[0].click();", element);
	    }
	 public static void safeClick(WebDriver driver, By locator ) {
	        int attempts = 0;

	        while (attempts < 3) {
	            try {
	                WebElement el = new WebDriverWait(driver, Duration.ofSeconds(10))
	                        .until(ExpectedConditions.elementToBeClickable(locator));
	                ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", el);
	                el.click();
	                return;
	            } catch (StaleElementReferenceException e) {
	                attempts++; // Retry fresh element
	            } catch (ElementClickInterceptedException e) {
	                // Fallback to JS click
	               WebElement el = driver.findElement(locator);
	               ((JavascriptExecutor) driver).executeScript("arguments[0].click();", el);                return;
	            }
	        }

	        throw new RuntimeException("❌ safeClick failed after 3 retries for: " + locator);
	    }
}
