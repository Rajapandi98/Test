package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.relevantcodes.extentreports.ExtentTest;

import wrappers.WebDriverWrapperImpl;
public class PIM_Page extends WebDriverWrapperImpl {

	public PIM_Page(RemoteWebDriver driver, ExtentTest test)
	{
		this.driver = driver;
		this.test = test;
		
		PageFactory.initElements(driver, this);
		
		if(!verifyTitle("OrangeHRM"))
		{
			reportStep("This is not a Home page!!", "FAIL");
		}
		
	}





             @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[1]/div/div[2]/div/div/input")
             private WebElement eleValue;

             @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[2]/div/div[2]/input")
             private WebElement eleId;
             
             
             
             @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[3]/div/div[2]/div/div")
             private WebElement dropDwn;
             
             @FindBy(xpath = "//*[contains(text(),'Freelance')]")
             private WebElement ddclk;
             
             
//             
//             @FindBy(xpath = "//*[text()='Past Employees Only']")
//             private WebElement ddclk1;
//             
             
             
             @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[6]/div/div[2]/div/div")
             private WebElement dropDwn1;
             
             
             @FindBy(xpath = "//*[contains(text(),'Software Architect')]")
             private WebElement ddclk2;
             
             
             
             
             @FindBy(xpath = "//*[@id=\"app\"]/div[1]/div[2]/div[2]/div/div[1]/div[2]/form/div[1]/div/div[7]/div/div[2]/div/div")
             private WebElement dropDwn2;
             
             @FindBy(xpath = "//*[text()='TechOps'][1]")
             private WebElement ddclk3;
             
             
             

             public PIM_Page enterName(String userName) throws Exception
			{
				
            	 type(eleValue, userName);
				
				return this;
			}
             

             public PIM_Page enterID(String empId) throws Exception
			{
				
            	 type(eleId, empId);
				
				return this;
			}
             
             
             
             

             public PIM_Page clk() throws Exception
			{
				Thread.sleep(2000);
            	 click(dropDwn);
				
				return this;
			} 
            
             
             

             public PIM_Page clickDropDown() throws Exception
			{
				
            	 click(ddclk);
				
				return this;
			} 
     
             
             
             
//             public PIM_Page clickDropDown1() throws Exception
// 			{
// 				
//             	 click(ddclk1);
// 				
// 				return this;
// 			} 
             
             
             
             
             
             public PIM_Page clk1() throws Exception
 			{
 				Thread.sleep(2000);
             	 click(dropDwn1);
 				
 				return this;
 			} 
             
             public PIM_Page clickDropDown2() throws Exception
 			{
 				
             	 click(ddclk2);
 				
 				return this;
 			} 
             
             
             
             
             
             
             public PIM_Page clk2() throws Exception
 			{
 				Thread.sleep(2000);
             	 click(dropDwn2);
 				
 				return this;
 			} 
             
             
             
             public PIM_Page clickDropDown3() throws Exception
 			{
 				
             	 click(ddclk3);
 				
 				return this;
 			} 
             
             
             
            









			
             
             
             
             
             
             
     
			}