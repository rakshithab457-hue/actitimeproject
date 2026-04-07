package com.actitime.generic;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.actitime.pom.Homepage;
import com.actitime.pom.Loginpage;

public class BaseClass {

	public  static WebDriver driver;
		@BeforeClass
		public void openBrowser()  {
			Reporter.log("Open Browser",true);
			driver=new ChromeDriver(); 
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
				//driver.get("http://localhost/login.do");
				
						
			}
		@AfterClass
		public void closeBrowser()  {
		Reporter.log("Open Browser",true);
		driver.close();
		}
		@BeforeMethod
		public void login() throws IOException  {
			Reporter.log("Open Browser",true);
			Filelib f=new Filelib();
			String url= f.getPropertyData("url");
			String un= f.getPropertyData("username");
			String pw= f.getPropertyData("password");
			driver.get(url);
			Reporter.log(un,true);
			Reporter.log(pw,true);
			Loginpage l=new Loginpage(driver);
			l.setlogin(un, pw);}
			
			 
			
			
//		@AfterMethod
//		public void logout() {
//			Reporter.log("Open Browser",true);
//			Homepage h= new Homepage(driver);
//			h.setlogout();
//			Reporter.log("logout",true);
			

	}


