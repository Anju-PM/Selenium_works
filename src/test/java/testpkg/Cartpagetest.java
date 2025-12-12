package testpkg;

import java.io.IOException;

import org.testng.annotations.Test;

import basepkg.Baseclass;

public class Cartpagetest extends Baseclass{
	
	//locate and click checkout button
	//form submission and click on continue button
    //locate and click on finish button
	//create a method for screenshot
	
	
	@Test
	public void formtest() 
	{
		ob.login("standard_user", "secret_sauce");
		obj.cart();
		obj.check();
		obj1.form("anjali", "mohan", "12345");
	}
	
	@Test
	public void screenshottest() throws IOException
	{
		obj1.screenshotpgm();
	}

}
