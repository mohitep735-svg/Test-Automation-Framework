package com.ui.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import static org.testng.Assert.*;

import org.apache.logging.log4j.Logger;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import static com.constants.Browser.*;
import com.constants.Browser;
import com.ui.listeners.MyRetryAnalyzer;
import com.ui.pages.HomePage;
import com.ui.pages.LoginPage;
import com.ui.pojo.User;
import com.utility.BrowserUtility;
import com.utility.LoggerUtility;

@Listeners({com.ui.listeners.TestListener.class})
public class LoginTest extends TestBase{
	Logger logger = LoggerUtility.getLogger(this.getClass());
	
	@Test(description="Verifies if the valid user able to login into the application", groups= {"Sanity"}, 
			dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider="LoginTestDataProvider")
	public void loginTest(User user) 
	{
		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(), 
				"Pratik Mohite");
	}
	/*
	
	@Test(description="Verifies if the valid user able to login into the application", groups= {"Sanity"}, 
			dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider="LoginCSVTestDataProvider")
	public void loginCSVTest(User user) 
	{
		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(), 
				"Pratik Mohite");
	}
	*/
	/*
	@Test(description="Verifies if the valid user able to login into the application", groups= {"Sanity"}, 
			dataProviderClass = com.ui.dataproviders.LoginDataProvider.class, dataProvider="LoginTestExcelDataProvider",
			retryAnalyzer=MyRetryAnalyzer.class)
	public void loginExcelTest(User user) 
	{
		assertEquals(homePage.goToLoginPage().doLoginWith(user.getEmailAddress(), user.getPassword()).getUserName(), 
				"Pratik Mohite1");
	}
	*/
	
}

