package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.relevantcodes.extentreports.ExtentTest;

import wrappers.WebDriverWrapperImpl;

public class AdminPage extends WebDriverWrapperImpl {
	


	public AdminPage(RemoteWebDriver driver, ExtentTest test)
	{
		this.driver = driver;
		this.test = test;
		
		PageFactory.initElements(driver, this);
		
		if(!verifyTitle("OrangeHRM"))
		{
			reportStep("This is not a Home page!!", "FAIL");
		}
		
	}
	

	
	

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/input")
    private WebElement eleValue;
	

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div/div[1]")
    private WebElement dropdown;
    

    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div")
    private WebElement dropdown1;
    
    
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[3]/div/div[2]/div/div/input")
    private WebElement empname;
    
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div")
    private WebElement dropdown2;
    
    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div/div[1]")
    private WebElement dropdown3;
    

    
    
    public AdminPage enterName(String userName) throws Exception
	{
		
   	 type(eleValue, userName);
		
		return this;
	}
    
    
    
    
    
    public AdminPage clk() throws Exception
	{
		Thread.sleep(2000);
    	 click(dropdown);
		
		return this;
	} 
    
    
    
    
    
    public AdminPage ddclk() throws Exception
  	{
  		
      	 click(dropdown1);
  		
  		return this;
  	} 
    
    public AdminPage empNamee(String userNamee) throws Exception
  	{
  		Thread.sleep(2000);
      	 type(empname, userNamee);
  		
  		return this;
  	} 
    
    
    
    
    
    
    
    public AdminPage clk1() throws Exception
	{
		Thread.sleep(2000);
    	 click(dropdown2);
		
		return this;
	} 
    
    
    public AdminPage clk2() throws Exception
   	{
   		
       	 click(dropdown3);
   		
   		return this;
   	} 
       
    
    
    
    
    
    
    
	
	
}
