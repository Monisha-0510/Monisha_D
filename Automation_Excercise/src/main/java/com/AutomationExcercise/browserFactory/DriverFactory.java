package com.AutomationExcercise.browserFactory;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverFactory {
    private WebDriver driver;
	public WebDriver intiateDriver(String browserName) {
		browserName=browserName.toLowerCase().trim();
		switch (browserName) {
		case "chrome": driver=new ChromeDriver();
		break;
		case "firefox": driver=new FirefoxDriver();
		break;
		case "edge": driver=new EdgeDriver();
		break;
		default: System.out.println("Invalid browser name specified");
		System.out.println("Supported browsers are Chrome/Firefox/Edge");
		break;
		}
		return driver;
	}
}
