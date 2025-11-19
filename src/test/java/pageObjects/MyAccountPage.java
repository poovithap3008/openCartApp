package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class MyAccountPage extends basePage{
	public MyAccountPage(WebDriver driver){
		super(driver);
	}
	
	By headerMessage=By.xpath("//h2[.='My Account']");
	By linklogout=By.xpath("//a[@class='list-group-item'][normalize-space()='Logout']");
	
	public boolean isMyAccountExists() {
		try {
		boolean msgStatus= driver.findElement(headerMessage).isDisplayed();
		return msgStatus;
		}
		catch(Exception e) {
			return false;
		}
	}
	
	public void clickLogout() {
		driver.findElement(linklogout).click();
	}
}
