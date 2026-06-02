package com.testing.test_maven_project.utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeDriverFactory implements DriverFactory {

	@Override
	public WebDriver getDriver() {
		return new EdgeDriver();
	}

}
