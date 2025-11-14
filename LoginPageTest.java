package DemoWebShopTests;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import BasePOM.BaseTest;
import DemoWebShopPOM.LoginPagePOM;

public class LoginPageTest extends BaseTest {
	
	@Test()
	public void LoginVerify()
	{
		
		LoginPagePOM log = new LoginPagePOM(driver);
		log.Logininputs("ford@mail.com", "Liya@0406");
		
	}
	
	
}
