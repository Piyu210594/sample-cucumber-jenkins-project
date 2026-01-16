package com.nopcommerce.demo.runner;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features",
        glue = "com.nopcommerce.demo.steps",
        plugin = {
                "pretty",
                "json:target/RunCuke/cucumber.json",
                "html:target/cucumber-reports/cucumber.html",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
        },
        tags = "@Sanity"


)
public class SanityRunCukeTest extends AbstractTestNGCucumberTests {


}