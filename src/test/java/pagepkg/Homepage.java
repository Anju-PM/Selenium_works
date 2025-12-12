package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class Homepage {

    WebDriver driver;
    @FindBy(xpath="//*[@id=\"header_container\"]/div[2]/div/span/select")WebElement filter;
    @FindBy(xpath="//option[@value='za']")WebElement a;
    @FindBy(xpath="//*[@id=\"add-to-cart-sauce-labs-backpack\"]")WebElement add;
    @FindBy(xpath="//*[@id=\"shopping_cart_container\"]/a")WebElement icon;
    @FindBy(xpath="//*[@id=\"checkout\"]")WebElement check;
	public Homepage(WebDriver driver)
	{
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	public void drop() throws InterruptedException
	{
		
		filter.click();
		a.click();
		Thread.sleep(3000);
		Select select = new Select(filter);
		select.selectByValue("za");
	}
	
	public void cart()
	{
		add.click();
		icon.click();
		
	}
	public void check()
	{
		check.click();
	}
	
	public String title()
	{
		return driver.getTitle();
	}
	
	
	//title verification
	//handle drop down
	//add to cart
	//click add to cart icon
	 
	

}
