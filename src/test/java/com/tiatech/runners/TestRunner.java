package com.tiatech.runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/Configuration.feature",
        glue = {
                "com.tiatech.stepdefinitions",
                "com.tiatech.hooks"
        },
        tags = "@Smoke",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        monochrome = true,
        publish = true
        // tags = "@smoke"   // optional
)
public class TestRunner extends AbstractTestNGCucumberTests {


}

