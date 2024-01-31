package com.test.testRunners;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(features = "src/test/resources/AppFeatures", dryRun = false, glue = { "com.test.stepDefinitions",
		"com.test.appHooks" }, plugin = { "pretty", "html:target/cucumberReport.html",
				"json:target/cucumberReport.json",
				"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:",
				"rerun:target/failed_scenarios.txt" }, monochrome = true, tags = "@CheckoutTest or @SearchTest")
public class TestNGRunner extends AbstractTestNGCucumberTests {

	@Override
	@DataProvider(parallel = true)
	public Object[][] scenarios() {
		return super.scenarios();
	}
}
