package pagepkg;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Cartpage {

		WebDriver driver;
		@FindBy(xpath="//*[@id=\"first-name\"]")WebElement fn;
		@FindBy(xpath="//*[@id=\"last-name\"]")WebElement ln;
		@FindBy(xpath="//*[@id=\"postal-code\"]")WebElement pc;
		@FindBy(xpath="//*[@id=\"continue\"]")WebElement cont;
		@FindBy(xpath="//*[@id=\"finish\"]")WebElement fin;
		
		public Cartpage(WebDriver driver)
		{
			// TODO Auto-generated constructor stub
			this.driver=driver;
			PageFactory.initElements(driver,this);
		}
		
		public void form(String fname,String lname,String code)
		{
			fn.sendKeys(fname);
			ln.sendKeys(lname);
			pc.sendKeys(code);
			cont.click();
			fin.click();
		}
		
		public void screenshotpgm() throws IOException
		{
			File s=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
			FileHandler.copy(s,new File("C:\\Users\\HP\\OneDrive\\Desktop\\Selenium Works\\Eclipse\\Screenshot\\page.png"));
			System.out.println("Successfully saved");
 
		}

}
