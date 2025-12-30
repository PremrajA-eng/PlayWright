package tests;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Playwright;

import base.BaseTest;

public class FirstTest extends BaseTest {

	@Test
	public void verifyTitle(){
		page.navigate("https://google.com/");
		
		if(page.isVisible(("button:has-text('Accept all')"))){
			page.click("button:has-text('Accept all')");
		}
		System.out.println("The Page Title is: " +page.title());
	}	
}
