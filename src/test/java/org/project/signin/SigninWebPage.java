package org.project.signin;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class SigninWebPage {
	WebDriver driver;
	public SigninWebPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(className="blp-age-gate__input-field")
	private List<WebElement> elems;
	
	@FindBy(className="blp-cookie-notice__btn--reject")
	private WebElement reject;
	
	@FindBy(id="js-trigger-cart")
	private WebElement cart;
	
	@FindBy(xpath="//div[@class='blp-cart-footer']//a")
	private WebElement view;
	
	@FindBy(name="username")
	private WebElement email;
	
	@FindBy(xpath="//div//button//span[contains(text(),'Continue')]")
	private WebElement emailClick;
	
	@FindBy(id="password")
	private WebElement pass;
	
	@FindBy(xpath="//div//button//span[contains(text(),'Sign in')]")
	private WebElement passClick;
	
	public List<WebElement> elems() {
		return elems;
	}
	
	public WebElement reject() {
		return reject;
	}
	
	public WebElement cart() {
		return cart;
	}
	
	public WebElement view() {
		return view;
	}
	
	public WebElement email() {
		return email;
	}
	
	public WebElement emailClick() {
		return emailClick;
	}
	
	public WebElement pass() {
		return pass;
	}
	
	public WebElement passClick() {
		return passClick;
	}

}
