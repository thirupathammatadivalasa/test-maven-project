package com.testing.test_maven_project;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

/**
 * Hello world!
 */
public class App {
    public static void main(String[] args) {
        System.out.println("Hello World!");
        
        EdgeDriver driver  = new EdgeDriver();
        driver.get("https://google.com");
    }
}
