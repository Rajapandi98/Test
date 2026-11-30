package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.relevantcodes.extentreports.ExtentTest;

import wrappers.WebDriverWrapperImpl;

public class Recruitment  extends WebDriverWrapperImpl {
	
	
	public Recruitment(RemoteWebDriver driver, ExtentTest test)
	{
		this.driver = driver;
		this.test = test;
		
		PageFactory.initElements(driver, this);
		
		if(!verifyTitle("OrangeHRM"))
		{
			reportStep("This is not a Home page!!", "FAIL");
		}
		
	}
	
	
	 @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/div[1]")
	    private WebElement dropdown;
	 

	 @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/div[1]")
	    private WebElement dropdown1;
	 
	 
	 
	
	 
	    public Recruitment ddclk() throws Exception
		{
			Thread.sleep(2000);
	    	 click(dropdown);
			
			return this;
		} 
	    

	    public Recruitment ddclk1() throws Exception
		{
			
	    	 click(dropdown1);
			
			return this;
		} 
	    
	    
	    
	    
	    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div/div[1]")
	    private WebElement dropdownn;
	 

	   @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/div/div/div[1]")
	    private WebElement dropdown2;
	 
	 
	 
	
	 
	    public Recruitment ddclk0() throws Exception
		{
			Thread.sleep(2000);
	    	 click(dropdownn);
			
			return this;
		} 
	    

	    public Recruitment ddclk2() throws Exception
		{
			
	    	 click(dropdown2);
			
			return this;
		} 
	    
	    
	    
	    
	    
	    
	    
	    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[3]/div/div[2]/div/div/div[1]")
	    private WebElement dropdown3;
	 

	   @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[3]/div/div[2]/div/div/div[1]")
	    private WebElement dropdown4;
	 
	 
	 
	
	 
	    public Recruitment ddclk3() throws Exception
		{
			Thread.sleep(2000);
	    	 click(dropdown3);
			
			return this;
		} 
	    

	    public Recruitment ddclk4() throws Exception
		{
			
	    	 click(dropdown4);
			
			return this;
		} 
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div/div[1]")
	    private WebElement dropdown5;
	 

	   @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[4]/div/div[2]/div/div/div[1]")
	    private WebElement dropdown6;
	 
	 
	 
	
	 
	    public Recruitment ddclk5() throws Exception
		{
			Thread.sleep(2000);
	    	 click(dropdown5);
			
			return this;
		} 
	    

	    public Recruitment ddclk6() throws Exception
		{
			
	    	 click(dropdown6);
			
			return this;
		}  
	    
	    
	    
	    
	    
	    

		@FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/div/div[1]/div/div[2]/div/div/input")
	     private WebElement eleValue;
		 
	    public Recruitment enterNamee(String userName) throws Exception
		{
			
	   	 type(eleValue, userName);
			
			return this;
		}
	    
	    
	    
	    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[2]/div/div[2]/div/div[2]/input")
	     private WebElement eleValue1;
	    
	    
	    
	    public Recruitment keywordss(String userName) throws Exception
		{
			
	   	 type(eleValue1, userName);
			
			return this;
		}
	    
	    
	    
	    @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[3]/div/div/div/div[2]/div/div/div[1]")
	    private WebElement dropdown7;
	 

	   @FindBy(xpath = "//div[text()='Manual']")
	    private WebElement dropdown8;
	 
	 
	 
	
	 
	    public Recruitment ddclk7() throws Exception
		{
			Thread.sleep(2000);
	    	 click(dropdown7);
			
			return this;
		} 
	    

	    public Recruitment ddclk8() throws Exception
		{
			
	    	 click(dropdown8);
			
			return this;
		}  
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	    
	
}
