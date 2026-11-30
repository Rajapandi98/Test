package testcases;


import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import pages.PIM_Page;
import wrappers.PreAndPost;

public class TC001_Login extends PreAndPost {
	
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
	public void LoginHRMApplication(String userName,String passWord) throws Exception
	{
		
		 new LoginPage(driver, test)
		.enterUserName(userName)
		.enterPassWord(passWord)
		.clickLoginButton();
//		new HomePage(driver, test)
//       .clkbtn();
		
		

		
	}

}
