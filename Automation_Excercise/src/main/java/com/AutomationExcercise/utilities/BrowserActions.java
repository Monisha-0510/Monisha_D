package com.AutomationExcercise.utilities;

import org.openqa.selenium.WebDriver;

public class BrowserActions {
       private WebDriver driver;
       
       public BrowserActions(WebDriver driver) {
    	   this.driver=driver;
       }
//       get, quit, maximize
       public void enterUrl(String url) {
    	   driver.get(url);
       }
       
       public void closeBrowser() {
    	   driver.quit();
       }
       
       public void maximizeBrowser() {
    	   driver.manage().window().maximize();
       }
       
}
