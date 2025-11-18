package page;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage {

	private WebDriver driver;

	private By emailTextbox = By.id("Email");
	private By passcode = By.id("Password");
	private By loginBtn = By.xpath("//*[@id=\"main\"]/div/section/div/div[2]/div[1]/div/form/div[3]/button");

	public LoginPage(WebDriver driver) {

		this.driver = driver;

	}

	public void addEmailTextbox(String username) {

		driver.findElement(emailTextbox).clear();
		driver.findElement(emailTextbox).sendKeys(username);
		

	}
	
	public void addPasscode(String password) {
		
		driver.findElement(passcode).clear();
		driver.findElement(passcode).sendKeys(password);
	}

	public void loginbtn() {

		driver.findElement(loginBtn).click();

	}
}
