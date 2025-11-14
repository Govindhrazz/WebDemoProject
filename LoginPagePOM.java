package DemoWebShopPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPagePOM {
	
	WebDriver driver;
	
	@FindBy(id="Email") WebElement email;
	@FindBy(id="Password") WebElement password;
	@FindBy(css = "input[value='Log in']") WebElement login;
	
	public LoginPagePOM(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void Logininputs(String mail, String pwd)
	{
		email.sendKeys(mail);
		password.sendKeys(pwd);
		login.click();
		System.out.println("Logged in Successfully");
	}
}
