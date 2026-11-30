package wrappers;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Calendar;

//import org.apache.pdfbox.exceptions.COSVisitorException;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;

import utils.DataInputProvider;
import utils.Reporter;

public class PreAndPost extends WebDriverWrapperImpl {
	
	public String browserName;
	public String dataExcelName;
	public String dataSheetName;
	
	
	

	@BeforeSuite()
	public void beforeSuite(){
		startResult();
	}

	@BeforeTest()
	public void beforeTest(){
		loadObjects();
	}
	
	@BeforeMethod()
	public void beforeMethod(){
		test = startTestCase(testCaseName, testDescription);
		//test.assignCategory(category);
		//test.assignAuthor(authors);
		launchBrowser(browserName);
	}
		
	@AfterSuite(alwaysRun=true)
	public void afterSuite(){
		endResult();
	}

	@AfterTest(alwaysRun=true)
	public void afterTest(){
		unloadObjects();
	}
	
	@AfterMethod(alwaysRun=true)
	public void afterMethod() throws IOException{
		String timeStamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(Calendar.getInstance().getTime());
		//resultList.add("Test Ends: " + timeStamp);
		 //write the test result pdf file with file name TestResult
		  //pdfUtility.WriteTestResultToPdfFile("TestResult"+timeStamp+".pdf", resultList); 
		endTestcase();
		//quitBrowser();
		
	}
	
	@DataProvider(name="fetchData")
	public Object[][] getData(){
		return DataInputProvider.getSheet(dataExcelName,dataSheetName);		
	}	
	
	
}






