package org.project.signin;
import org.project.BaseClass;

import java.util.List;

import org.openqa.selenium.WebElement;

public class SignIn extends BaseClass {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver",
				"C:\\Users\\vvela\\eclipse-workspace\\AutomateWeb\\Driver\\chromedriver.exe");

		BaseClass b = new BaseClass();
		b.launchBrowser();
		b.launchUrl("https://www.bricklink.com/v2/main.page");
		System.out.println("url located and website loaded");
		
		SigninWebPage s = new SigninWebPage(b.driver);
		List<WebElement> elems = s.elems();
		String[] values = { "2", "0", "0", "3" };
		for (int i = 0; i < elems.size(); i++) {
			elems.get(i).sendKeys(values[i]);
		}
		System.out.println("Birth Day asked and input is given successfully");

		s.reject().click();
		System.out.println("Reject all cookies button clicked");

		WebElement cart = s.cart();
		b.moveTo(cart);
		System.out.println("I can't find sign in option, so I move my mouse over cart");

		WebElement view = s.view();
		b.moveToClick(view);
		System.out.println("move to the cart button and clicked the button, it loaded sign in page");

		WebElement email = s.email();
		b.type(email, "speedmonster004007@gmail.com");
		
		s.emailClick().click();
		System.out.println("user name sended and clicked successfully");

		WebElement pass = s.pass();
		b.type(pass, "A0B0I0N0@z");
		
		s.passClick().click();
		System.out.println("pass word sended and clicked sign in, successfully loaded account verification page");

	}

}
