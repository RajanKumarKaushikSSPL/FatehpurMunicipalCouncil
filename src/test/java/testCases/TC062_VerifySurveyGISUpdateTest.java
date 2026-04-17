package testCases;

import java.util.Set;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.CitizenPage;
import pageObjects.DashBoardPage;
import pageObjects.LoginPage;
import pageObjects.SearchSurveyPropertyPage;

import pageObjects.SurveyPropertyListPage;
import testBase.BaseClass;

public class TC062_VerifySurveyGISUpdateTest extends BaseClass {
	
	@Test(groups={"Sanity","Master","Regression"})
	public void verify_SurveyGISUpdate() {
		
	logger.info("*****Starting TC062_VerifySurveyGISUpdateTest*****");
	
	try {
		CitizenPage cp=new CitizenPage(driver);
		
		String parentWindow = driver.getWindowHandle();
		cp.clickBtnOfficalLogin();
		logger.info("Clicked on Official Login Button..");
				
		Set<String> allWindows = driver.getWindowHandles();
				
		for (String window : allWindows) {
		    if (!window.equals(parentWindow)) {
			driver.switchTo().window(window);
		    break;
		  }
		}

		//LoginPage
		LoginPage lp=new LoginPage(driver);
				
		lp.setUserName(p.getProperty("username"));
		logger.info("Entered Valid username..");
				
	    lp.setPassword(p.getProperty("password"));
		logger.info("Entered Valid Password..");
				
		lp.clickLogin();
	    logger.info("Clicked on Login Button..");
	    
	    Thread.sleep(3000);
	    
	    //DashBoardPage
	    DashBoardPage dp=new DashBoardPage(driver);
	    
	    dp.clickPropertySurveyMenu();
	    logger.info("Clicked on property survey menu..");
	    
	    Thread.sleep(2000);
	    
	    dp.scrollTillSurveyGISUpdateSubmenu();;
	    logger.info("Scrolled till survey GIS update submenu..");
	    
        Thread.sleep(3000);
	    
	    dp.clickSurveyGISUpdateSubMenu();;
	    logger.info("Clicked on survey GIS update submenu..");
	    
	    Thread.sleep(2000);
	    
	    dp.scrollTillUpMost();
	    logger.info("Scrolled till upper most of web page..");
	    
	    Thread.sleep(2000);
	    
	    SearchSurveyPropertyPage sspp=new SearchSurveyPropertyPage(driver);
	    
	    boolean targetpage1=sspp.displayPlainTextSearchSurveyProperty();
	    logger.info("Validating search survey property page..");
	    
	    sspp.selectWardNoDropDown("1");
	    logger.info("Selected ward no. ..");
	    
	    sspp.clickSearch();
	    logger.info("Clicked on search button..");
	    
	    Thread.sleep(3000);
	    
	    SurveyPropertyListPage splp=new SurveyPropertyListPage(driver);
	    
	    boolean targetpage2 =splp.displayPlainTextSurveyPropertyList();
	    
	    Assert.assertTrue(targetpage1);
	    
	    Assert.assertTrue(targetpage2);
	    
	    }catch(Exception e) {
			logger.error("Test failed..");
			logger.debug("Debug logs..");
		    Assert.fail();
		}
	    
	    logger.info("*****Finished TC062_VerifySurveyGISUpdateTest*****");
	}


}
