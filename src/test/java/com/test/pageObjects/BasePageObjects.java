package com.test.pageObjects;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.test.utils.Message;

public class BasePageObjects {

	WebDriver driver;
	WebDriverWait wait;
	String parentWindow;

	protected BasePageObjects(WebDriver driver) {
		this.driver = driver;
		wait = new WebDriverWait(driver, Duration.ofSeconds(40));
	}

	public void launchURL(String URL) {
		driver.get(URL);
		driver.getWindowHandle();
	}

	protected void hardWait(int seconds) {
		try {
			Thread.sleep((long) seconds * 1000);

		} catch (InterruptedException ex) {
			ex.printStackTrace();
		}
	}

	public void switchToWindowByNumber(int windowNumber) {
		// Get Parent window handle
		parentWindow = driver.getWindowHandle();

		// Get all window handles
		Set<String> windowHandles = driver.getWindowHandles();

		// Check if the given window number is within the available windows
		if (windowNumber >= 1 && windowNumber <= windowHandles.size()) {
			// Convert the set of handles to a list for easy indexing
			List<String> windowHandlesList = new ArrayList<>(windowHandles);

			// Switch to the desired window by index
			driver.switchTo().window(windowHandlesList.get(windowNumber - 1));
		} else {
			System.out.println("Invalid window number: " + windowNumber);
		}
	}

	public void switchToWindow() {
		Set<String> windowHandles = driver.getWindowHandles();
		Iterator<String> it = windowHandles.iterator();
		parentWindow = it.next();
		String childWindow = it.next();
		driver.switchTo().window(childWindow);
	}

	public void switchToParentWindow() {
		driver.switchTo().window(parentWindow);
	}

	public void closeWindow() {
		String windowHandle = driver.getWindowHandle();
		Message.log("Closing the Window handle: " + windowHandle);
		hardWait(1);
		driver.close();
		Message.action("Closed the Window handle: " + windowHandle);
	}

}
