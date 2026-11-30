package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.relevantcodes.extentreports.ExtentTest;

import wrappers.WebDriverWrapperImpl;

public class LoginPage extends WebDriverWrapperImpl {
	
	public LoginPage(RemoteWebDriver driver, ExtentTest test)
	{
		this.driver = driver;
		this.test = test;
		
		PageFactory.initElements(driver, this);
		
		if(!verifyTitle("OrangeHRM"))
		{
			reportStep("This is not a login page!!", "FAIL");
		}
		
	}
	
	@FindBy(name = "username")
	private WebElement eleUserName;
	
	@FindBy(xpath = "//input[@name='password']")
	private WebElement elePassWord;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement eleLoginButton;
	
	

	public LoginPage enterUserName(String userName) throws Exception
	{
		
		type(eleUserName, userName);
		
		return this;
	}
	
	public LoginPage  enterPassWord(String passWord) throws Exception
	{
		type(elePassWord, passWord);
		return this;
	}
	
	
	public HomePage clickLoginButton() throws Exception
	{
		click(eleLoginButton);
		
		return new HomePage(driver,test);
	}
	

}
