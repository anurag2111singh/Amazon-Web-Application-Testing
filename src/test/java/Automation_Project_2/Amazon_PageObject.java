package Automation_Project_2;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Amazon_PageObject 
{
	WebDriver driver;
	
	// Constructor
	Amazon_PageObject(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	// Locators
	@FindBy(xpath="//*[@id=\"twotabsearchtextbox\"]")
		WebElement searchbox;
	@FindBy(xpath="//*[@id=\"nav-search-submit-button\"]")
		WebElement submit;
	@FindBy(xpath="//*[@id=\"ewc-compact-actions-container\"]/div/div[2]/span/span/a")
		WebElement cart;
	@FindBy(xpath="//*[@id=\"sc-buy-box-ptc-button\"]/span/input")
		WebElement proceed_to_buy;
	@FindBy(xpath="//*[@id=\"p_123/234394\"]/span/a/div/label/i")
		WebElement checkbox;
	@FindBy(xpath="//h2[contains(@aria-label,'Mens Nike Quest')]")
		WebElement shoe1;
	@FindBy(xpath="//input[contains(@id,'add-to-cart-button')]")
		WebElement atc1;
	@FindBy(xpath="//*[@id=\"twotabsearchtextbox\"]")
		WebElement search2;
	@FindBy(xpath="//*[@id=\"nav-search-submit-button\"]")
		WebElement submit2;
	@FindBy(xpath="//*[@id=\"a-autoid-5-announce\"]")
		WebElement laptop;
	@FindBy(xpath="//span[contains(@data-itemid,'57af31cc-d284-481d-9ed0-5707e769a0aa')]//button[contains(@data-action,'a-stepper-decrement')]")
		WebElement Lremove;
	
	// Action Methods
	public void Search(String srch) throws InterruptedException
	{
		searchbox.sendKeys(srch);
		Thread.sleep(1000);
	}
	
	public void SubmitSearch() throws InterruptedException
	{
		submit.click();
		Thread.sleep(1500);
	}
	
	public void ScrollDown() throws InterruptedException
	{
		Actions act = new Actions(driver);
		for (int i=1; i<=3;i++)
		{
			act.sendKeys(Keys.PAGE_DOWN).perform();
			Thread.sleep(400);
		}
		Thread.sleep(500);
	}
	
	public void ClickCheckbox() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView()", checkbox);
		Thread.sleep(800);
		checkbox.click();
		Thread.sleep(1000);
	}	
	
	//String parenthandle = driver.getWindowHandle();

	public void Shoe1() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView()", shoe1);
		Thread.sleep(800);
		shoe1.click();
		
	}
	
	public void ATC_And_Buy() throws InterruptedException
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	    wait.until(ExpectedConditions.numberOfWindowsToBe(2));
	    
	    String shoe1page = driver.getWindowHandle();
	    Set<String> allWindowHandles = driver.getWindowHandles();
	    for (String handle : allWindowHandles) 
	    {
	        if (!handle.equals(shoe1page)) 
	        {
	            driver.switchTo().window(handle); 
	            break;
	        }
	    }
	    
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView()", atc1);
		Thread.sleep(1000);
		atc1.click();
		Thread.sleep(1500);
		
		//Searching Laptop
		js.executeScript("arguments[0].scrollIntoView()", search2);
		Thread.sleep(800);
		search2.clear();
		Thread.sleep(800);
		search2.sendKeys("Laptop");
		Thread.sleep(800);
		submit2.click();
		Thread.sleep(1500);
		
		Actions act = new Actions(driver);
	    for (int i=1;i<=3;i++)
	    {
	    	act.sendKeys(Keys.PAGE_DOWN).perform();
	    	Thread.sleep(500);
	    }
	    
	    js.executeScript("arguments[0].scrollIntoView()", laptop);
		Thread.sleep(1000);
		laptop.click();
		Thread.sleep(1000);
		
		for (int i=1; i<=3;i++)
		{
			act.sendKeys(Keys.PAGE_UP).perform();
			Thread.sleep(400);
		}
		Thread.sleep(500);
		
		js.executeScript("arguments[0].scrollIntoView()", cart);
		Thread.sleep(1500);
		cart.click();
		Thread.sleep(2000);
		
		/*js.executeScript("arguments[0].scrollIntoView()", Lremove);
		Thread.sleep(1500);
		Lremove.click();
		Thread.sleep(1500);*/
		
		js.executeScript("arguments[0].scrollIntoView()", proceed_to_buy);
		Thread.sleep(1500);
		proceed_to_buy.click();
		Thread.sleep(4000);
		System.out.println("Clicked on Proceed to Buy Button");
		
	}
}
