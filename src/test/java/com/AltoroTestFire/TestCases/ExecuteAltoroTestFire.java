package com.AltoroTestFire.TestCases;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.AltoroTestFire.Pages.LoginAltoroTestFire;

import Helper.BrowserFactory;

public class ExecuteAltoroTestFire {
	@Test
	public void CheckValidUser() {

		WebDriver driver = BrowserFactory.BrowserOptions("chrome",
				"https://altoro.testfire.net/login.jsp");
		LoginAltoroTestFire loginAltoroTestFire = PageFactory.initElements(driver, LoginAltoroTestFire.class);
		loginAltoroTestFire.login_AltoroTestFire("jsmith", "demo123");
	}
}
