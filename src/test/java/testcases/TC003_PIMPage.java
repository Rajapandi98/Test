package testcases;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.HomePage;
import pages.LoginPage;
import pages.PIM_Page;
import wrappers.PreAndPost;

public class TC003_PIMPage extends PreAndPost {
	
	@BeforeClass
	public void setData()
	{
		testCaseName     = "Pim test case";
		testDescription  ="This is pim page to enter employee info";
		dataExcelName    ="Adactin_Test";
		dataSheetName    ="AdactinLogin";
		browserName ="chrome";
	}
	
	@Test(dataProvider="fetchData")
	public void pIMM(String userName,String passWord) throws Exception
	{
		
		
		 new LoginPage(driver, test)
			.enterUserName(userName)
			.enterPassWord(passWord)
			.clickLoginButton()
			//home pim
		     .clkbtn()
		     .enterName("RAJ")
		     //PIM elements
			.enterID("7857")
			.clk()
			.clickDropDown()
			//new PIM_Page(driver, test)
			//.clickDropDown1();
			.clk1()
		    .clickDropDown2()
			.clk2()
			.clickDropDown3();
		
	}

	

}
 
	
	


