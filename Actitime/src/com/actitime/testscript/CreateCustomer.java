package com.actitime.testscript;



import static org.testng.Assert.fail;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.actitime.generic.BaseClass;
import com.actitime.generic.Filelib;
import com.actitime.pom.Homepage;
import com.actitime.pom.TaskPage;
@Listeners(com.actitime.generic.ListnerImplementation.class)
@Test
public class CreateCustomer extends BaseClass {
	public void testCreateCustomer() throws InterruptedException, IOException {
		Reporter.log("CreateCustomer", true);
		Filelib f=new Filelib();
		String customername = f.getExcelData("Create Customer", 1, 3);
		String customerDescription = f.getExcelData("Create Customer", 1, 4);
		Homepage e= new Homepage(driver);
		 e.setTaskbtn();
		 
		 TaskPage t=new TaskPage(driver);
         t.getAddnewbtn().click();
         t.getNewcustomerbtn().click();
         t.getCustomername().sendKeys(customername);
         t.getCustomerdescp().sendKeys(customerDescription);
         t.getCustomerdropdown().click();
         t.getOurcompnaybtn().click();
         Thread.sleep(2000);
         t.getCreatecustomerbtn().click();
         WebDriverWait wait=new WebDriverWait(driver,Duration.ofSeconds(10));
         wait.until(ExpectedConditions.textToBePresentInElement(t.getactualcustomer(),customername ));
         String actualcustomer=t.getactualcustomer().getText();
         Assert.assertEquals(actualcustomer, customername);

	}}
