package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.relevantcodes.extentreports.ExtentTest;

import wrappers.WebDriverWrapperImpl;

public class HomePage extends WebDriverWrapperImpl{

	
	public HomePage(RemoteWebDriver driver, ExtentTest test)
	{
		this.driver = driver;
		this.test = test;
		
		PageFactory.initElements(driver, this);
		
		if(!verifyTitle("OrangeHRM"))
		{
			reportStep("This is not a Home page!!", "FAIL");
		}
		
	}
	
	
	//======This is for PIM Menu=====//


      @FindBy(xpath="//span[text()='PIM']")
	  private WebElement clkbtn;
      
      
	
	  public PIM_Page clkbtn () throws Exception
	  {
		
		click(clkbtn);
		
	return new PIM_Page(driver, test);
	  }
	
	  
	
	//======This is for Admin Menu=====//
      
      @FindBy(xpath="//span[text()='Admin']")
	  private WebElement clkbtn1;
      
	
      
	  
	  public AdminPage clkbtn1 () throws Exception
	  {
		
		click(clkbtn1);
		
		return new AdminPage(driver, test);
	  }
	  
	  //=======This for Recruitment========//
	  
	  
	 @FindBy(xpath="//span[text()='Recruitment']")
	  private WebElement clkbtn2;
     
	
     
	  
	  public Recruitment clkbtn2 () throws Exception
	  {
		
		click(clkbtn2);
		
		return new Recruitment(driver, test);
	  
	  }
	  
	  
	  
	  }