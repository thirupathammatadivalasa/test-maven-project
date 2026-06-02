package com.testing.test_maven_project.stepdefinitions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.testing.test_maven_project.utils.ChromeDriverFactory;
import com.testing.test_maven_project.utils.DriverFactory;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class W3Schools {
	DriverFactory factory = new ChromeDriverFactory();
	
	WebDriver driver = factory.getDriver();
	
	@When("user opens W3Schools website")
	public void openW3schools() throws InterruptedException {
		driver.get("https://www.w3schools.com");
		Thread.sleep(3000);
		
	}
	
	@When("user clicks on javascipt link in menu")
	public void clickOnJavascript() {
		WebElement jslink = driver.findElement(By.xpath("//a [@title='JavaScript Tutorial']"));
		jslink.click();
	}
	
	@Then("search results for {string} should be displayed in javascript")
	public void search_results_for_should_be_displayed(String product) {

	    try {
	    	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    	WebElement productElement  = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//h1[contains(text(), 'JavaScript Tutorial')]")));
		    if(!productElement.isDisplayed()) {
		    	throw new io.cucumber.java.PendingException();
		    }
		    System.out.println("Element displayed succesfully"+ productElement.getText());
			
		} catch(Exception exception){
			throw exception;
		}
	    finally {
	    	driver.close();
	    	driver.quit();
		}
	}
	
	
	

	    
		
	}
    





//driver.get("https://www.w3schools.com/");
//driver.manage().window().maximize();
//WebElement inputSearchBox = driver.findElement(By.xpath("//input[@type='text' and @id='search2']"));
//inputSearchBox.sendKeys("java");
//WebElement button = driver.findElement(By.xpath("//button[@id='learntocode_searchbtn']"));
//GenericMethods.click(button);
//WebElement jsVar = driver.findElement(By.xpath("//div[@id='leftmenuinnerinner']/a[text()='JS Variables']"));
//GenericMethods.click(jsVar);
//WebElement textElement = driver.findElement(By.xpath("//div[@class='ws-info']/h2[contains(text(), 'Data Containers')]"));
//JavascriptExecutor jsExecutor = (JavascriptExecutor)driver;
//jsExecutor.executeScript("arguments[0].scrollIntoView({block: 'center'});", textElement);
//if(textElement.isDisplayed()) {
//	System.out.println("TC Success");
//}else {
//	System.out.println("TC Failed");
//}
//Thread.sleep(3000);
//}catch(Exception exception) {
//
//}finally {
//
//driver.close();
//driver.quit();
//}
