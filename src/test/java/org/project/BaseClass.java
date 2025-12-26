package org.project;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

import java.time.Duration;

public class BaseClass {

	public WebDriver driver;

	public Actions ac;

	// Launch Browser
	public void launchBrowser() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}

	// Launch URL
	public void launchUrl(String url) {
		driver.get(url);
	}

	// Find Element
	public WebElement findElement(By locator) {
		return driver.findElement(locator);
	}

	// Click Action
	public void click(By locator) {
		findElement(locator).click();
	}

	// Send Keys
	public void type(WebElement el, String value) {
		el.sendKeys(value);
	}

	// Get Title
	public String getTitle() {
		return driver.getTitle();
	}

	// Close Browser
	public void closeBrowser() {
		driver.quit();
	}

	public void moveTo(WebElement el) {
		ac = new Actions(driver);
		ac.moveToElement(el).perform();
	}

	public void moveToClick(WebElement el) {
		ac = new Actions(driver);
		ac.moveToElement(el).click().perform();
	}
}