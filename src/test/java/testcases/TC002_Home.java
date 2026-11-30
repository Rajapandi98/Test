package testcases;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import pages.PIM_Page;
import wrappers.PreAndPost;

public class TC002_Home extends PreAndPost {
	
	@BeforeClass
	public void setData()
	{
		testCaseName     = "Login test case";
		testDescription  ="This is login page for login to CRM application";
		dataExcelName    ="Adactin_Test";
		dataSheetName    ="AdactinLogin";
		browserName ="chrome";
	}
	
	
	@Test(dataProvider="fetchData")
	
	public void Home(String userName, String passWord ) throws Exception
	{
		
		 new LoginPage(driver, test)
			.enterUserName(userName)
			.enterPassWord(passWord)
			.clickLoginButton();

		 
		 //====	For HomePage PIM====//
		 
	    new HomePage(driver, test)
		.clkbtn();
		 
		 //=======For HomePage Admin====//
		 
		  new HomePage(driver, test)
			.clkbtn1();

		//For Recruitment===//
		
		 new HomePage(driver, test)
			.clkbtn2();

	
	}



}
