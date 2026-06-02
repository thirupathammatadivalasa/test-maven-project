package com.testing.test_maven_project.stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class LoginStep {

    @Given("user launches browser")
    public void user_launches_browser() {

        System.out.println("Browser launched");
    }

    @When("user opens login page")
    public void user_opens_login_page() {

        System.out.println("Login page opened");
    }

    @When("user enters username and password")
    public void user_enters_username_and_password() {

        System.out.println("Credentials entered");
    }

    @When("user clicks login button")
    public void user_clicks_login_button() {

        System.out.println("Login button clicked");
    }

    @Then("user should navigate to homepage")
    public void user_should_navigate_to_homepage() {

        System.out.println("Homepage displayed");
    }
}