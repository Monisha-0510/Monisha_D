package com.AutomationExercise.base;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import com.AutomationExcercise.browserFactory.DriverFactory;
import com.AutomationExcercise.pageObjects.HomePage;
import com.AutomationExcercise.pageObjects.TestCasePage;
import com.AutomationExcercise.utilities.BrowserActions;
import com.AutomationExcercise.utilities.ReadConfigFile;

public class BaseTest {
       private WebDriver driver;
       private DriverFactory driverFactory;
       protected BrowserActions browserActions;
       protected ReadConfigFile readConfigFile;
       protected HomePage homePage;
       protected TestCasePage testCasePage;
       
       @BeforeMethod
       public void launchBrowser() throws IOException {
    	   driverFactory =new DriverFactory();
    	   readConfigFile = new ReadConfigFile();
    	   driver = driverFactory.intiateDriver("Chrome");
    	   browserActions =new BrowserActions(driver);
    	   browserActions.enterUrl(readConfigFile.readProperty("testUrl"));
    	   homePage = new HomePage(driver);
       }
       
       @AfterMethod
       public void terminateBrowser() {
    	   browserActions.closeBrowser();
       }
}
