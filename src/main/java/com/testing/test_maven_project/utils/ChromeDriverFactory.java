package com.testing.test_maven_project.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class ChromeDriverFactory implements DriverFactory {
	private static WebDriver driver;

	@Override
	public WebDriver getDriver() {
		if(driver == null) {
			driver =  new ChromeDriver();
		}
		return driver;
	}

}
