package Automation_Project_2;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Amazon_Test 
{
	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		ChromeOptions options = new ChromeOptions();
		options.addArguments("disable-infobars");
		options.addArguments("--user-agent=Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/120.0.0.0 Edge/120.0.0.0 Safari/537.36");
		options.setExperimentalOption("excludeSwitches", new String[]{"enable-automation"});
		driver = new ChromeDriver(options);
		driver.get("https://www.amazon.in");
		driver.manage().window().maximize();
	}
	
	@Test(priority=1)
	public void SearchShoes() throws InterruptedException
	{
		Amazon_PageObject apo = new Amazon_PageObject(driver);
		
		apo.Search("Nike shoes for man");
	}
	
	@Test(priority=2)
	public void SubmitSearchShoes() throws InterruptedException
	{
		Amazon_PageObject apo = new Amazon_PageObject(driver);
		
		apo.SubmitSearch();
	}
	
	@Test(priority=3)
	public void NikeCheckbox() throws InterruptedException
	{
		Amazon_PageObject apo = new Amazon_PageObject(driver);
		
		apo.ClickCheckbox();
	}
	
	@Test(priority=4)
	public void Scroll() throws InterruptedException
	{
		Amazon_PageObject apo = new Amazon_PageObject(driver);
		
		apo.ScrollDown();
	}
	
	@Test(priority=5)
	public void GoToShoe1() throws InterruptedException
	{
		Amazon_PageObject apo = new Amazon_PageObject(driver);
		
		apo.Shoe1();
	}
	
	@Test(priority=6)
	public void ATC_And_Buy() throws InterruptedException
	{
		Amazon_PageObject apo = new Amazon_PageObject(driver);
		
		apo.ATC_And_Buy();
	}
	
	@AfterClass
	void tearDown()
	{
		driver.quit();
	}
}
