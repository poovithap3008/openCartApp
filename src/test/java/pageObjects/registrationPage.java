package pageObjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class registrationPage extends basePage{
	
	
	public registrationPage(WebDriver driver){
		super(driver);
	}
	
	
	By txtFname= By.name("firstname");
	By txtLname= By.name("lastname");
	By txtEmail= By.name("email");
	By textPassword= By.name("password");
	By textPasswordconfirm= By.name("confirm");
	By textTelephone=By.name("telephone");
	By chkAgree= By.xpath("//input[@name='agree']");
	By btnContinue= By.xpath("//input[@value='Continue']");
	By strMessage= By.xpath("//div[@id=\"content\"]/h1");
	
	
	
	
	public void setFirstName(String firstName) {
		driver.findElement(txtFname).sendKeys(firstName);
	}
	public void setLastName(String lastName) {
		driver.findElement(txtLname).sendKeys(lastName);
	}
	public void setEmail(String email) {
		driver.findElement(txtEmail).sendKeys(email);
	}
	public void setTelephone(String Telephone) {
		driver.findElement(textTelephone).sendKeys(Telephone);
	}
	public void setPassword(String password) {
		driver.findElement(textPassword).sendKeys(password);
	}
	public void setPasswordConfirm(String passwordConfirm) {
		driver.findElement(textPasswordconfirm).sendKeys(passwordConfirm);
	}
	public void clickAgree() {
		driver.findElement(chkAgree).click();
	}
	public void clickContinue() {
		driver.findElement(btnContinue).click();
	}
	public String confirmMsg() {
		try {
			return driver.findElement(strMessage).getText();
		}
		catch(Exception e) {
			return e.getMessage();
		}
	}
 
 

}
