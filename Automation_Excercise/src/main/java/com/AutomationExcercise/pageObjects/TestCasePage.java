package com.AutomationExcercise.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TestCasePage extends BasePage {
       final private By pageHeading = By.xpath("//h2[@class=\"title text-center\"]");
       
       public TestCasePage(WebDriver driver) {
    	   super(driver);
       }
       
       public boolean validateTestCaseHeading() {
    	   return driver.findElement(pageHeading).isDisplayed();
       }
}
