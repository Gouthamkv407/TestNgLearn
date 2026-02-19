package testnglearning;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class FirstTest {
	WebDriver driver;
	@BeforeMethod
	public void setUp()
	{
		driver = new EdgeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}
	@Test
	public void FacebookTest() throws Exception
	{
		driver.get("http://www.facebook.com");
		Thread.sleep(3000);
		driver.findElement(By.id("email")).sendKeys("Goutham@gamil.com");
		driver.manage().window().maximize();
	}
	
	@Test
	public void GoogleTest()
	{
		driver.get("http://www.google.com");
		driver.findElement(By.id("APjFqb")).sendKeys("Thalapathy Vijay" + Keys.ENTER);
	}
	
	@AfterMethod
	public void tearDown()
	{
		driver.quit();
	}
	
}
