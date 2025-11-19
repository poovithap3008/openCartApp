package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends basePage{
	
	public LoginPage(WebDriver driver){
		super (driver);
	}
	
	By txtemail= By.id("input-email");
	By txtPassword= By.id("input-password");
	By btnLogin=By.xpath("//input[@value='Login']");
	
	
	public void setEmail(String email) {
		driver.findElement(txtemail).sendKeys(email);
	}
	public void setPassword(String password) {
		driver.findElement(txtPassword).sendKeys(password);
	}
	public void clickLogin() {
		driver.findElement(btnLogin).click();
	}
}
