package DemoWebShopPOM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class CartPagePOM {
	WebDriver driver;
	
	@FindBy(id="CountryId") WebElement country;
	@FindBy(id="termsofservice") WebElement terms;
	@FindBy(id="checkout") WebElement checkout;

	public CartPagePOM(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	public void CartInputs()
	{
		Select select = new Select(country);
		select.selectByVisibleText("India");
		terms.click();
		checkout.click();
	}
}
