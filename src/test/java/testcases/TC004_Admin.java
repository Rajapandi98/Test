package testcases;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.AdminPage;
import pages.HomePage;
import pages.LoginPage;
import wrappers.PreAndPost;

public class TC004_Admin extends PreAndPost {


	@BeforeClass
	public void setData()
	{
		testCaseName     = "Admin test case";
		testDescription  ="This is Admin page to enter systen users";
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
			// HomePage
			.clkbtn1()
			//HomePage Elements 
			.enterName("Raj")
			.clk()
			.ddclk()
			.empNamee("Mano")
		    .clk1()
			.clk2();
}
}