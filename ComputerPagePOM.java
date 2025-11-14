package DemoWebShopPOM;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ComputerPagePOM {
	WebDriver driver;
	
	@FindBy(xpath="//div[@class='attributes']/dl/dd[1]/ul/li/label") List<WebElement> processor;
	@FindBy(xpath="//div[@class='attributes']/dl/dd[2]/ul/li/label") List<WebElement> ram;
	@FindBy(xpath="//div[@class='attributes']/dl/dd[3]/ul/li/label") List<WebElement> hdd;
	@FindBy(xpath="//div[@class='attributes']/dl/dd[4]/ul/li/label") List<WebElement> software;
	@FindBy(id="addtocart_74_EnteredQuantity") WebElement qty;
	@FindBy(id="add-to-cart-button-74") WebElement addtocart;
	@FindBy(xpath="//a[@class='ico-cart']/span") WebElement cart;
	
	public ComputerPagePOM(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	
	public void computerspec(String proc, String Ram, String HDD, String soft, String Qty)
	{
		for( WebElement process: processor)
		{
			
			if(process.getText().contains(proc))
			{
			System.out.println(process.getText());
			process.click();
			break;
		}
			
			if (process.isSelected())
			{
				String selected = process.getAttribute(proc);
				System.out.println(selected);
			}
			
	}
		
		
		for(WebElement RAM: ram)
		{
			if(RAM.getText().contains(Ram))
			{
				System.out.println(RAM.getText());
				RAM.click();
			}
				
		}
		for(WebElement Hdd: hdd)
		{
			if(Hdd.getText().contains(HDD))
			{
				System.out.println(Hdd.getText());
				Hdd.click();
			}
		}
		for(WebElement soft1: software)
		{
			if(soft1.getText().contains(soft))
			{
				System.out.println(soft1.getText());
				soft1.click();
			}
		}
		
		qty.clear();
		qty.sendKeys(Qty);
		addtocart.click();
		Actions actions = new Actions(driver);
		actions.moveToElement(cart).perform();
		cart.click();
		
		
	
	}

}
