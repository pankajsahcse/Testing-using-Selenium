import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class AlertTest {

	WebDriver driver;

	@BeforeClass
	public void setup() throws InterruptedException {

		driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://the-internet.herokuapp.com/javascript_alerts");

		Thread.sleep(3000);
	}

	@Test(priority = 1)
	public void simpleAlertTest() throws InterruptedException {

		driver.findElement(By.xpath("//button[text()='Click for JS Alert']")).click();

		Alert alert = driver.switchTo().alert();

		Thread.sleep(3000);

		System.out.println(alert.getText());

		alert.accept();

		Thread.sleep(3000);

		String result = driver.findElement(By.id("result")).getText();

		Assert.assertEquals(result, "You successfully clicked an alert");
	}

	@Test(priority = 2)
	public void confirmAlertTest() throws InterruptedException {

		driver.findElement(By.xpath("//button[text()='Click for JS Confirm']")).click();

		Alert alert = driver.switchTo().alert();

		Thread.sleep(3000);

		alert.dismiss();

		Thread.sleep(3000);

		String result = driver.findElement(By.id("result")).getText();

		Assert.assertEquals(result, "You clicked: Cancel");
	}

	@Test(priority = 3)
	public void promptAlertTest() throws InterruptedException {

		driver.findElement(By.xpath("//button[text()='Click for JS Prompt']")).click();

		Alert alert = driver.switchTo().alert();

		Thread.sleep(3000);

		alert.sendKeys("Pankaj");

		Thread.sleep(3000);

		alert.accept();

		Thread.sleep(3000);

		String result = driver.findElement(By.id("result")).getText();

		Assert.assertEquals(result, "You entered: Pankaj");
	}

	@AfterClass
	public void closeBrowser() throws InterruptedException {

		Thread.sleep(5000);

		driver.quit();
	}
}


/*
 * I am a JS Alert 
 * PASSED: AlertTest.promptAlertTest 
 * PASSED:AlertTest.confirmAlertTest PASSED: AlertTest.simpleAlertTest
 * 
 * =============================================== 
 * Default test Tests run: 3,
 * Failures: 0, Skips: 0 
 * ===============================================
 * 
 * 
 * =============================================== 
 * Default suite Total tests
 * run: 3, Passes: 3, Failures: 0, Skips: 0
 * ===============================================
 */