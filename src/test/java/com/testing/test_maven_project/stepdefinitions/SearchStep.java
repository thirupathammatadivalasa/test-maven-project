package com.testing.test_maven_project.stepdefinitions;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.testing.test_maven_project.utils.ChromeDriverFactory;
import com.testing.test_maven_project.utils.DriverFactory;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class SearchStep {
	DriverFactory factory = new ChromeDriverFactory();
	
	WebDriver driver = factory.getDriver();
	
	@Given("user launches Chrome browser")
	public void openBrowser() {
		driver.manage().window().maximize();
		
	}
	
	@When("user opens Amazon website")
	public void user_opens_amazon_website() throws Exception {
	    driver.get("https://amazon.in");
	    Thread.sleep(10000);
	}

	@When("user searches for {string}")
	public void user_searches_for1(String searchString) {
	    WebElement searchElement = driver.findElement(By.xpath("//div/input[@id = 'twotabsearchtextbox']"));
	    searchElement.sendKeys(searchString);
	    
	}

	@When("user clicks on search button")
	public void user_clicks_on_search_button() {
	    // Write code here that turns the phrase above into concrete actions
	    WebElement searchIcon = driver.findElement(By.xpath("//input[@id=\"nav-search-submit-button\"]"));
	    searchIcon.click();
	}

	@Then("search results for {string} should be displayed")
	public void search_results_for_should_be_displayed(String product) {

	    try {
	    	WebElement productElement = driver.findElement(By.xpath("//div[@id='a-page']//span[contains(text(), '"+product+"')]"));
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

