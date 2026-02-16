package utils;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ReMethods 
{
	 public static void selectDropdownByIndex(WebDriver driver,int optionIndex) {
	        String xpath = String.format("(//li[@role='option'])[%d]", optionIndex);
	        driver.findElement(By.xpath(xpath)).click();
	    }
}
