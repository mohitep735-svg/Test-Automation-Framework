package com.ui.tests;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.constants.Browser;
import com.ui.pages.HomePage;
import com.ui.pages.LoginPage;
import com.utility.BrowserUtility;

public class LoginTestOld {

	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		HomePage homePage = new HomePage(Browser.CHROME, false);
		LoginPage loginPage = homePage.goToLoginPage();
		loginPage.doLoginWith("xomat55495@obcma.com", "Password");
	}

}
