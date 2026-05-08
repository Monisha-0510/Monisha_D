package com.AutomationExcercise.testCases;

import org.testng.Assert;
import org.testng.Reporter;

import com.AutomationExercise.base.BaseTest;

public class TestCase1 extends BaseTest {
       
	public void validateTestCasePage() {
		String expectedHomePageTitle = readConfigFile.readProperty("expectedHomepageTitle");
		String actualTitle = homePage.validateHomePageTitle();
		Assert.assertEquals(actualTitle, expectedHomePageTitle);
		Reporter.log("TestCase-1 validated and homepage displayed");
		testCasePage= homePage.clickOnTestCaseBtn();
		boolean actualTestCaseHeading = testCasePage.validateTestCaseHeading();
		Assert.assertTrue(actualTestCaseHeading);
		Reporter.log("Testcase-1 is validated and TestCase page displayed");
		
	}
}
