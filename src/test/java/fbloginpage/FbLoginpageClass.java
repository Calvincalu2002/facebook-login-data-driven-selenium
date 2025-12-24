package fbloginpage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class FbLoginpageClass {

	
	
	WebDriver driver;
	
	
	@FindBy(xpath="//*[@id=\"email\"]")
	WebElement fbusername;
	
	@FindBy(xpath="//*[@id=\"pass\"]")
	WebElement fbpassword;
	
	@FindBy(xpath="(//*[contains(@name,'login')])[2]")
	WebElement fbloginbtn;
	
	public FbLoginpageClass(WebDriver driver) {
		// TODO Auto-generated constructor stub
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	
	public void setvalues(String username,String password) {
		fbusername.sendKeys(username);
		fbpassword.sendKeys(password);
//		fbusername.clear();
//		fbpassword.clear();
	}
	
	public void clickbtn() {
		fbloginbtn.click();
	}
}
