package basepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import pagepkg.Cartpage;
import pagepkg.Homepage;
import pagepkg.Swag_login;

public class Baseclass {
	public static WebDriver driver;
	public Swag_login ob;
	public Homepage obj;
	public Cartpage obj1;
	@BeforeClass
	public void setup()
	{
		ChromeOptions options=new ChromeOptions();
		options.addArguments("--incognito");
		
		driver=new ChromeDriver(options);
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		
	}
@BeforeMethod
public void objmethod()
{
	ob=new Swag_login(driver);
	obj=new Homepage(driver);
	obj1=new Cartpage(driver);	
}


   



}