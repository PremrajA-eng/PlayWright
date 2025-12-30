package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Page;

import base.BaseTest;

public class LoginTest extends BaseTest {

	  @Test
	  void test() {
	    page.navigate("https://www.facebook.com/");
	    page.getByTestId("royal-email").click();
	    page.getByTestId("royal-email").fill("arupremraj@gmail.com");
	    page.getByTestId("royal-email").press("Tab");
	    page.getByTestId("royal-pass").fill("asdkasdea");
	    page.getByTestId("royal-login-button").click();
	    page.navigate("https://www.facebook.com/login/?privacy_mutation_token=eyJ0eXBlIjowLCJjcmVhdGlvbl90aW1lIjoxNzYzNDg3NTEzLCJjYWxsc2l0ZV9pZCI6MzgxMjI5MDc5NTc1OTQ2fQ%3D%3D&next");
	   
	  }
	  }
	
