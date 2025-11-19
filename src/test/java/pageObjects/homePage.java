package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class homePage extends basePage{
	public homePage(WebDriver driver){
		super(driver);	
	}
	
	By linkMyAccount= By.xpath("//a/span[.='My Account']");
	By linkRegister= By.xpath("//li/a[.='Register']");
	By linkLogin= By.linkText("Login");
	
	public void clickMyAccount() {
		driver.findElement(linkMyAccount).click();
	}
	public void clickRegister() {
		driver.findElement(linkRegister).click();
	}
	public void clickLogin() {
		driver.findElement(linkLogin).click();
	}
}
