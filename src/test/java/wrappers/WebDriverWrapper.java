package wrappers;

import org.openqa.selenium.WebElement;

public interface WebDriverWrapper {
		
		/**
		 * This method will launch the given browser and maximize the browser and set the
		 * wait for 30 seconds and load the url
		 * @author Manikandan
		 * @param browser - The browser of the application to be launched
		 * @param url - The url with http or https
		 * 
		 */
		public void launchBrowser(String browser);

		/**
		 * This method will type the value to the text field using id attribute to locate
		 * 
		 * @param idValue - id of the webelement
		 * @param data - The data to be sent to the webelement
		 * @author Manikandan
		 * @throws Exception 
		 */
		public void typeById(String idValue, String data) throws Exception;
		public void type(WebElement eleValue, String data) throws Exception;
		
		/**
		 * This method will type the value to the text field using name attribute to locate
		 * 
		 * @param nameValue - name of the webelement
		 * @param data - The data to be sent to the webelement
		 * @author Manikandan
		 */
		public void typeByName(String nameValue, String data);		
		
		/**
		 * This method will type the value to the text field using xpath attribute to locate
		 * 
		 * @param xpathValue - name of the webelement
		 * @param data - The data to be sent to the webelement
		 * @author Manikandan
		 */
		public void typeByXpath(String xpathValue, String data);


		/**
		 * This method will verify the title of the browser 
		 * @param title - The expected title of the browser
		 * @author Manikandan
		 * @return 
		 */
		public boolean verifyTitle(String title);
		
		/**
		 * This method will verify the given text
		 * @param id - The locator of the object in id
		 * @param text  - The text to be verified
		 * @author Manikandan
		 */
		public void verifyTextById(String id, String text);
		
		/**
		 * This method will verify the given text
		 * @param xpath - The locator of the object in xpath
		 * @param text  - The text to be verified
		 * @author Manikandan
		 */
		public void verifyTextByXpath(String xpath, String text);
		
		/**
		 * This method will verify the given text
		 * @param xpath - The locator of the object in xpath
		 * @param text  - The text to be verified
		 * @author Manikandan
		 */
		public void verifyTextContainsByXpath(String xpath, String text);

		/**
		 * This method will verify the given text
		 * @param xpath - The locator of the object in xpath
		 * @param text  - The text to be verified
		 * @author Manikandan
		 */
		public void verifyTextContainsById(String id, String text);



		/**
		 * This method will click the element using id as locator
		 * @param id  The id (locator) of the element to be clicked
		 * @author Manikandan
		 */
		public void clickById(String id);

		/**
		 * This method will click the element using id as locator
		 * @param id  The id (locator) of the element to be clicked
		 * @author Manikandan
		 */
		public void clickByClassName(String classVal);
		
		/**
		 * This method will click the element using name as locator
		 * @param name  The name (locator) of the element to be clicked
		 * @author Manikandan
		 */
		public void clickByName(String name);
		

		/**
		 * This method will click the element using link name as locator
		 * @param name  The link name (locator) of the element to be clicked
		 * @author Manikandan
		 */
		public void clickByLink(String name);

		/**
		 * This method will click the element using xpath as locator
		 * @param xpathVal  The xpath (locator) of the element to be clicked
		 * @author Manikandan
		 */
		public void clickByXpath(String xpathVal);
		
		/**
		 * This method will get the text of the element using id as locator
		 * @param xpathVal  The id (locator) of the element 
		 * @author Manikandan
		 */
		public String getTextById(String idVal);

		/**
		 * This method will get the text of the element using xpath as locator
		 * @param xpathVal  The xpath (locator) of the element 
		 * @author Manikandan
		 */
		public String getTextByXpath(String xpathVal);

		/**
		 * This method will select the drop down visible text using id as locator
		 * @param id The id (locator) of the drop down element
		 * @param value The value to be selected (visibletext) from the dropdown 
		 * @author Manikandan
		 */
		public void selectVisibileTextById(String id, String value);
		
		/**
		 * This method will select the drop down using index as id locator
		 * @param id The id (locator) of the drop down element
		 * @param value The value to be selected (visibletext) from the dropdown 
		 * @author Manikandan
		 */
		public void selectIndexById(String id, int index);
		
		/**
		 * This method will switch to the parent Window
		 * @author Manikandan
		 */
		public void switchToParentWindow(String WinHandle);
		
		/**
		 * This method will move the control to the last window
		 * @author Manikandan
		 */
		public void switchToLastWindow();
		
		/**
		 * This method will accept the alert opened
		 * @author Manikandan
		 */
		public void acceptAlert();
		
		/**
		 * This method will close all the browsers
		 * @author Manikandan
		 */
		public void closeBrowser();
		
		/**
		 * This method will take snapshot
		 * @author Manikandan
		 */
		public long takeSnap();
		
		/**
		 * This method will close active browser
		 * @author Manikandan
		 */
		public void closeActiveBrowser();		

		/**
		 * This method will close all the browsers
		 * @author Manikandan
		 */
		public void closeAllBrowsers();
		
		

}
