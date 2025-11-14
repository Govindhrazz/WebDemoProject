package DemoWebShopTests;

import java.io.IOException;

import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import DemoWebShopPOM.LoginPagePOM;
import DemoWebShopPOM.ProductsPagePOM;

public class ProductsPageTest extends LoginPageTest{
	
	@Test
	public void productverify() throws IOException
	{
		LoginPagePOM log = new LoginPagePOM(driver);
		log.Logininputs("ford@mail.com", "Liya@0406");
		ProductsPagePOM pp = new ProductsPagePOM(driver);
		pp.productcheck();
		pp.screenshot();
		pp.buildcomputer();
		
	}
	
	
}
