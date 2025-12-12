package testpkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import basepkg.Baseclass;
import pagepkg.Swag_login;

public class Swaglogintest extends Baseclass {
	
	
	
	@Test(priority=1)
	public void login_validation()
	{
		ob.login("standard_user","secret_sauce");
	}
	
	@Test(priority=2)
	public void logincheck()
	{
		
		String expurl="https://www.saucedemo.com/";//login page
		String acturl=ob.urlvalidation();
		if(expurl.equals(acturl))
		{
			System.out.println("Login fail");
		}
		else
		{
			System.out.println("Login pass");
		}
	}
	

}
