package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.How;


public class SurveyPropertyListPage extends BasePage {

	public SurveyPropertyListPage(WebDriver driver) {
		super(driver);
	}
	
	@FindBy(how=How.XPATH,using="//span[text()='Survey Property List']")  
	WebElement textPlainSurveyPropertyList;
	
	
   public boolean displayPlainTextSurveyPropertyList() {
		try {
			return textPlainSurveyPropertyList.isDisplayed();
		}catch(Exception e) {
			return false;
		}
	}
	
	
}
