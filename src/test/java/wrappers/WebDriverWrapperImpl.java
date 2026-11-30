package wrappers;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.ElementNotVisibleException;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriverException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.Select;

import com.relevantcodes.extentreports.ExtentTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import utils.Reporter;


public class WebDriverWrapperImpl extends Reporter implements WebDriverWrapper {
	public RemoteWebDriver driver;
	
	public WebDriverWrapperImpl(RemoteWebDriver driver, ExtentTest test) {
        this.driver = driver;
        this.test=test;
   }

	
	protected static Properties prop;
	public String sUrl,primaryWindowHandle,sHubUrl,sHubPort,sBrowser,sFileUploadPath;
	int i=1;
	
	public WebDriverWrapperImpl() {
		Properties prop = new Properties();
		try {
			prop.load(new FileInputStream(new File("./src/test/resources/config.properties")));
			sHubUrl = prop.getProperty("HUB");
			sHubPort = prop.getProperty("PORT");
			sUrl = prop.getProperty("URL");
			sBrowser = prop.getProperty("BROWSER");
			sFileUploadPath = prop.getProperty("UPLOADFILEPATH");
			
			
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	
	
	
	public void launchBrowser(String browser) {
		// TODO Auto-generated method stub
		try
		{
		if(browser.equalsIgnoreCase("Chrome")){
//			System.setProperty("webdriver.chrome.driver", "./Driver/chromedriver.exe");  
//			ChromeOptions options = new ChromeOptions();
//			options.setBinary("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe");
//			driver = new ChromeDriver(options);
			
//			//===========1============//
			System.setProperty("webdriver.chrome.driver", 
	  				"./Driver/chromedriver.exe");
			   driver = new ChromeDriver();
			   //===========2===========//
			
				//System.setProperty("webdriver.chrome.driver", "./driver/chromedriver.exe");
//			   ChromeOptions options = new ChromeOptions();
//			    options.setBinary("C:\\Program Files\\Google\\Chrome\\Application\\chrome.exe");
//			     //driver = new ChromeDriver(options);
//			    
//			    WebDriverManager.chromedriver().setup();
//			    driver = new ChromeDriver(options);
//			    
//		
			
			
			System.out.println("The chrome browser launched successfully.");
			reportStep("The chrome browser launched successfully.", "PASS");
		}
		else if(browser.equalsIgnoreCase("Firefox")){
			System.setProperty("webdriver.gecko.driver", "./drivers/geckodriver.exe");	
			driver = new FirefoxDriver() ;
			System.out.println("The Firefox browser launched successfully.");
			reportStep("The Firefox browser launched successfully", "PASS");
		}
		driver.get(sUrl);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		}
		catch(WebDriverException e)
		{
			//e.printStackTrace();
			System.out.println("Browser not exists");
			reportStep("Browser not exists", "FAIL");
		}
		catch(NullPointerException e1)
		{
			e1.printStackTrace();
			System.out.println("Check the browser name, may be it wrong!!");
			reportStep("Check the browser name, may be it wrong!!", "FAIL");
			
		}
		finally
		{		
			takeSnap();
		
		}

	}
	
	public void loadObjects() {
		prop = new Properties();
		try {
			prop.load(new FileInputStream(new File("./src/test/resources/object.properties")));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public void unloadObjects() {
		prop = null;
	}

	public void typeById(String idValue, String data) throws Exception {
		try
		{
		driver.findElementById(idValue).sendKeys(data);
		reportStep("The value entered Successfully", "PASS");
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + idValue);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			throw new Exception("Browser closed");
			
		}
		finally
		{
		takeSnap();
		//System.out.println("The text field is typeed with value "+data);
		}
	}

	public void typeByName(String nameValue, String data) {
		// TODO Auto-generated method stub
		try
		{
		driver.findElementByName(nameValue).sendKeys(data);
		reportStep("The value entered Successfully", "PASS");
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + nameValue);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			//throw new Exception("Browser closed");
			
		}
		finally
		{
		takeSnap();
		System.out.println("The text field is typeed with value "+data);
		}
		
		}

	public void typeByXpath(String xpathValue, String data) {
		// TODO Auto-generated method stub
		try
		{
		driver.findElementByXPath(xpathValue).sendKeys(data);
		System.out.println("The text field is typeed with value "+data);
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + xpathValue);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			//throw new Exception("Browser closed");
		}
		finally
		{		
		takeSnap();
		
		}
	}

	public boolean verifyTitle(String title){
		boolean bReturn = false;
		try{
			if (driver.getTitle().equalsIgnoreCase(title)){
				reportStep("The title of the page matches with the value :"+title, "PASS");
				//resultList.add("The title of the page matches with the value :"+title+ ", PASS");
				bReturn = true;
			}else{
				reportStep("The title of the page:"+driver.getTitle()+" did not match with the value :"+title, "FAIL");
			    //resultList.add("The title of the page:"+driver.getTitle()+" did not match with the value :"+title+ ", FAIL");
			}
		}catch (Exception e) {
			reportStep("Unknown exception occured while verifying the title", "FAIL");
			//resultList.add("Unknown exception occured while verifying the title, FAIL");
		}
		return bReturn;
	}


	public void verifyTextById(String id, String text) {
		// TODO Auto-generated method stub
		String txt = driver.findElementById(id).getText();
		
		try
		{
		if (txt.contains(text))
		{
			System.out.println("The verified field successfully with text by id "+id + " and text: " +text);
		}
		}
		catch(ElementNotVisibleException e)
		{			
			System.out.println("Element not available" + id);
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			//throw new Exception("Browser closed");
		}				
		finally
		{
			takeSnap();
		}
		
	}

	public void verifyTextByXpath(String xpath, String text) {
		// TODO Auto-generated method stub
		String txt = driver.findElementByXPath(xpath).getText();
		try
		{
		if (txt.contains(text))
		{			
			System.out.println("The verified field successfully with xpath and content "+text);
		}
		else
		{			
			System.out.println("The verified field failed with xpath and content "+text);
			
		}
		}
		catch(Exception e)
		{
		}
		finally
		{
			takeSnap();
		}
		
	}

	public void verifyTextContainsByXpath(String xpath, String text) {
		// TODO Auto-generated method stub
		String txt = driver.findElementByXPath(xpath).getText();
		if (txt.contains(text))
		{
			takeSnap();
			System.out.println("The verified field successfully with xpath and content "+text);
		}
		else
		{
			takeSnap();
			System.out.println("The verified field failed with xpath and content "+text);
		}
	}

	public void verifyTextContainsById(String id, String text) {
		String txt = driver.findElementById(id).getText();
		if (txt.contains(text))
		{
			takeSnap();
			System.out.println("The verified field successfully with xpath and content "+text);
		}
		else
		{
			takeSnap();
			System.out.println("The verified field failed with xpath and content "+text);			
		}
		
	}

	public void clickById(String id) {
		// TODO Auto-generated method stub
		try
		{
		driver.findElementById(id).click();
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + id);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			//throw new Exception("Browser closed");
		}
		finally
		{		
		takeSnap();
		System.out.println("Selected or Clicked as "+ id);
		}
	}

	public void clickByClassName(String classVal) {
		// TODO Auto-generated method stub
		try
		{
		driver.findElementByClassName(classVal).click();
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + classVal);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			//throw new Exception("Browser closed");
		}
		finally
		{
		takeSnap();
		System.out.println("Selected or Clicked as "+ classVal);
		}

	}

	public void clickByName(String name) {
		// TODO Auto-generated method stub
		try
		{
		driver.findElementByClassName(name).click();
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + name);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			//throw new Exception("Browser closed");
		}
		finally
		{
				takeSnap();
		System.out.println("Selected or Clicked as "+ name);
		}
	}

	public void clickByLink(String name) {
		// TODO Auto-generated method stub
		try
		{
		driver.findElementByLinkText(name).click();
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + name);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			//throw new Exception("Browser closed");
		}
		finally
		{
		takeSnap();
		System.out.println("Link "+name+" is clicked sucessfully");
		}
	}

	public void clickByXpath(String xpathVal) {
		// TODO Auto-generated method stub
		try
		{
		driver.findElementByXPath(xpathVal).click();
		}  
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + xpathVal);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			//throw new Exception("Browser closed");
		}
		finally
		{
		takeSnap();
		System.out.println("Selected or Clicked as "+ xpathVal);
		}
	}

	public String getTextById(String idVal) {
		// TODO Auto-generated method stub
		String txt = null;
		try 
		{
			 txt = driver.findElementById(idVal).getText();
			
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + idVal);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			//throw new Exception("Browser closed");
		}
		finally
		{	
			takeSnap();
			//System.out.println("Extract text successfully based on the id: "+ idVal);
		}
		return txt;
	}

	public String getTextByXpath(String xpathVal) {
		// TODO Auto-generated method stub
		String txt = driver.findElementByXPath(xpathVal).getText();
		takeSnap();
		System.out.println("Extract text successfully based on the id: "+ xpathVal);
		
			return txt;
		
	}

	public void selectVisibileTextById(String id, String value) {
		// TODO Auto-generated method stub
		WebElement dropdown1=driver.findElementById(id);
		Select db1=new Select(dropdown1);
		db1.selectByVisibleText(value);
		takeSnap();
		System.out.println("The dropdown is selected with value "+value);

	}

	public void selectIndexById(String id, int index) {
		// TODO Auto-generated method stub
		WebElement dropdown1=driver.findElementById(id);
		Select db1=new Select(dropdown1);
		db1.selectByIndex(index);
		takeSnap();
		System.out.println("The dropdown is selected with index "+index);


	}

	public void switchToParentWindow(String winHandle) {
		// TODO Auto-generated method stub
		driver.switchTo().window(winHandle);
		takeSnap();
		System.out.println("Switched to Parent window "+winHandle);
		driver.close();

	}

	public void switchToLastWindow() {
		// TODO Auto-generated method stub
		String str = null;
		driver.switchTo().window(str);
		takeSnap();
		System.out.println("Switched to Parent Last window ");
	}

	public void acceptAlert() {
		// TODO Auto-generated method stub
		driver.switchTo().alert().accept();
		takeSnap();
		System.out.println("Accept alert");
	}

	public void closeBrowser() {
		// TODO Auto-generated method stub
		driver.quit();

	}

	public long takeSnap(){
		long number = (long) Math.floor(Math.random() * 900000000L) + 10000000L; 
		try {
			FileUtils.copyFile(driver.getScreenshotAs(OutputType.FILE) , new File("./reports/images/"+number+".jpg"));
		} catch (WebDriverException e) {
			reportStep("The browser has been closed.", "FAIL");
			//resultList.add("The browser has been closed., FAIL");
		} catch (IOException e) {
			reportStep("The snapshot could not be taken", "WARN");
			//resultList.add("The snapshot could not be taken, WARN");
		}
		return number;
	}

	




	public void type(WebElement eleValue, String data) throws Exception {
		// TODO Auto-generated method stub
		
		try
		{
			eleValue.sendKeys(data);
		reportStep("The value entered Successfully", "PASS");
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element not available" + eleValue);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			throw new Exception("Browser closed");
			
		}
		finally
		{
		takeSnap();
		//System.out.println("The text field is typeed with value "+data);
		}
		
	}

	
	public void click(WebElement eleValue) throws Exception {
		// TODO Auto-generated method stub
		
		try
		{
			eleValue.click();
		reportStep("The value clicked Successfully", "PASS");
		}
		catch(NoSuchElementException e)
		{
			e.printStackTrace();
			System.out.println("Element could not clicked" + eleValue);			
		}
		catch(WebDriverException e)
		{
			e.printStackTrace();
			System.out.println("Browser not exists");
			throw new Exception("Browser closed");
			
		}
		finally
		{
		takeSnap();
		
		}
		
	}



	public void closeActiveBrowser() {
		// TODO Auto-generated method stub
		
	}



	public void closeAllBrowsers() {
		// TODO Auto-generated method stub
		
	}


}








