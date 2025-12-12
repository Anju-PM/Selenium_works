package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Swag_login {
	
	WebDriver driver;
	@FindBy(xpath="//*[@id=\"user-name\"]")WebElement username;
	@FindBy(xpath="//*[@id=\"password\"]")WebElement pass;
	@FindBy(xpath="//*[@id=\"login-button\"]")WebElement log;
	
	public Swag_login(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	public void login(String un,String pswd)
	{
		username.sendKeys(un);
		pass.sendKeys(pswd);
		log.click();
	}
	public String urlvalidation()
	{
		return (driver.getCurrentUrl());
		
	}

}

