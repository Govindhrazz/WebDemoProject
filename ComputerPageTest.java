package DemoWebShopTests;

import java.io.IOException;

import org.testng.annotations.Test;

import DemoWebShopPOM.ComputerPagePOM;
import DemoWebShopPOM.LoginPagePOM;
import DemoWebShopPOM.ProductsPagePOM;

public class ComputerPageTest extends ProductsPageTest {
	
	@Test
	public void ComputeraddVerify() throws IOException
	{
	LoginPagePOM log = new LoginPagePOM(driver);
	log.Logininputs("ford@mail.com", "Liya@0406");
	ProductsPagePOM pp = new ProductsPagePOM(driver);
	pp.productcheck();
	pp.screenshot();
	pp.buildcomputer();
	ComputerPagePOM cp = new ComputerPagePOM(driver);
	cp.computerspec("Fast", "8GB", "400GB", "Image", "2");
	}
}
