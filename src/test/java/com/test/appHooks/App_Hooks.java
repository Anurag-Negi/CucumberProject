package com.test.appHooks;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import com.test.utils.Message;
import com.test.utils.automations.TestInitialization;

import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;

public class App_Hooks {

	private WebDriver driver;
	TestInitialization test;

	public App_Hooks(TestInitialization test) {
		this.driver = test.driver;
		this.test = test;
	}

	@After
	public void closeSession() {
		driver.quit();
		Message.action("Closed The Browser Session");
	}
	
	@AfterStep
	public void takeScreenShot(Scenario scenario) throws IOException {
		if(scenario.isFailed()) {
			File shot = ((TakesScreenshot)(driver)).getScreenshotAs(OutputType.FILE);
			byte[] data = FileUtils.readFileToByteArray(shot);
			scenario.attach(data, "image/png", driver.getCurrentUrl());
		}
	}
}
