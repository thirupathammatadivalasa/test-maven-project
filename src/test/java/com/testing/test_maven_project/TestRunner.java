package com.testing.test_maven_project;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;


@CucumberOptions(

features = "src/test/resources/Features",
glue = "com.testing.test_maven_project.stepdefinitions",

plugin = {
        "pretty",
        "html:target/cucumber-report.html",
        "json:target/cucumber.json",
        "junit:target/cucumber.xml"
}
)

public class TestRunner extends AbstractTestNGCucumberTests {

}