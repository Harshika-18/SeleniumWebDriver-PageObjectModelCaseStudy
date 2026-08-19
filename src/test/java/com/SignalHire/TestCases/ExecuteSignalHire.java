package com.SignalHire.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.SignalHire.Pages.LoginSignalHire;

import Helper.BrowserFactory;

public class ExecuteSignalHire {
	@Test
	public void CheckValidUser() {

		WebDriver driver = BrowserFactory.BrowserOptions("chrome",
				"https://www.signalhire.com/login");
		LoginSignalHire loginPageSignalHire = PageFactory.initElements(driver, LoginSignalHire.class);
		loginPageSignalHire.login_SignalHire("reshmaailuri9100@gmail.com", "Reshma@9193");
	}
}
