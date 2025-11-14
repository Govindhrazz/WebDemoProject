package DemoWebShopPOM;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.util.List;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class ProductsPagePOM
{
	WebDriver driver;
	
	@FindBy(linkText = "Log out") WebElement logout;
	@FindBy(xpath="//ul[@class='top-menu']/li") List<WebElement> products;
	@FindBy(linkText = "Build your own expensive computer") WebElement computer;
	
	public ProductsPagePOM(WebDriver driver)
	{
		this.driver= driver;
		PageFactory.initElements( driver, this);
	}
	
	public void productcheck()
	{
		boolean isVisible = logout.isDisplayed();
		Assert.assertTrue(isVisible, "Logout is not Visible");
		
		for( WebElement product: products)
		{
			System.out.println(product.getText());
		}
		System.out.println("No.of Products :" + products.size());
		
		
		
		
	}
	public void screenshot() throws IOException
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,700)");
		
		TakesScreenshot ts = (TakesScreenshot)driver;
		File file = ts.getScreenshotAs(OutputType.FILE);
		Path destination = Paths.get("C:\\Screenshots\\WebDemo.png");
		Files.move(file.toPath(), destination,StandardCopyOption.REPLACE_EXISTING);
		System.out.println("Screenshot saved at:" + destination );
		
		
	}
	
	public void buildcomputer()
	{
		computer.click();
		System.out.println("Clicked on Build your own expensive computer");
	}
	

}
