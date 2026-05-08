package com.AutomationExcercise.pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage extends BasePage {
       final private By testCaseElement =By.xpath("(//a[@href='/test_cases'])[1]");
       
       public HomePage(WebDriver driver) {
    	   super(driver);
       }
       
       public String validateHomePageTitle() {
    	   return driver.getTitle();
       }
       
       public TestCasePage clickOnTestCaseBtn() {
    	   driver.findElement(testCaseElement).clear();
		   return new TestCasePage(driver);
		   
       }
       
}
