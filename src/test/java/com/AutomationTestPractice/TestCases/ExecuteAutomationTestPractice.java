package com.AutomationTestPractice.TestCases;

import org.openqa.selenium.WebDriver;


import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.AutomationTestPractice.Pages.LoginAutomationTestPractice;

import Helper.BrowserFactory;

public class ExecuteAutomationTestPractice {
	@Test
	public void CheckValidUser() {

		WebDriver driver = BrowserFactory.BrowserOptions("chrome",
				"https://practicetestautomation.com/practice-test-login/");
		LoginAutomationTestPractice loginAutomationTestPractice = PageFactory.initElements(driver, LoginAutomationTestPractice.class);
		loginAutomationTestPractice.login_AutomationTestPractice("student", "Password123");
	}
}
