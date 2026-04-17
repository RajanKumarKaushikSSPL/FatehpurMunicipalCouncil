package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;
import org.openqa.selenium.support.ui.Select;

public class SearchSurveyPropertyPage extends BasePage {

	public SearchSurveyPropertyPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(how=How.XPATH,using="//span[text()='Search Survey Property']")  
	WebElement textPlainSearchSurveyPropery;
	
	@FindBy(how=How.XPATH,using="//select[@id='ward_no']")  
	WebElement drpDwnWardNo;
	
	@FindBy(how=How.XPATH,using="//input[@id='Search']")  
	WebElement btnSearch;
	
	public boolean displayPlainTextSearchSurveyProperty() {
		try {
			return textPlainSearchSurveyPropery.isDisplayed();
		}catch(Exception e) {
			return false;
		}
	}
	
	public void selectWardNoDropDown(String option) {
		Select s=new Select(drpDwnWardNo);
		s.selectByVisibleText(option);
	}
	
	public void clickSearch() {
		btnSearch.click();
	}


}
