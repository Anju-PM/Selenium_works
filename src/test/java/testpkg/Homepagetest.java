package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Homepagetest extends Baseclass {
	
	@Test(priority=1)
	public void validation()
	{
		String exp="Swaglab";
		String act=obj.title();
		if(exp.equals(act))
		{
			System.out.println("fail");
		}
		else
		{
			System.out.println("pass");
		}
	
	}
	@Test(priority=2)
	public void dropdowntest() throws InterruptedException
	
	{
		ob.login("standard_user", "secret_sauce");
		obj.drop();
		//obj.selectFilterOption("za");
	}
	
	@Test(priority=3)
	public void carttest()
	{
		obj.cart();
	}
	
	@Test(priority=4)
	public void checktest()
	{
		obj.check();
		obj1.form("anjali", "mohan", "12345");
	}
	
	
	//@Test(priority=1) method for title verification
    //@Test(priority=2) method for drop down handling
	//@Test(priority=3)method for add to cart

}
