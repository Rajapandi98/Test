package testcases;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pages.AdminPage;
import pages.HomePage;
import pages.LoginPage;
import pages.Recruitment;
import wrappers.PreAndPost;

public class TC005_Recruitment extends PreAndPost {
	
	@BeforeClass
	public void setData()
	{
		testCaseName     = "Recruitment test case";
		testDescription  ="This is Recruitment page to enter candidates info";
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
			//home recruitment
			.clkbtn2()
			//recruitment element
			.ddclk()	
			.ddclk1()
			.ddclk0()
			.ddclk2()
			.ddclk3()
			.ddclk4()
			.ddclk5()
			.ddclk6()
			.enterNamee("kavin")
			.keywordss("employee,hr")
			.ddclk7()
			.ddclk8();
		
		
		
		
		
}
}