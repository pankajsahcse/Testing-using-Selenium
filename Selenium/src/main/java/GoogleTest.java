import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class GoogleTest {

	WebDriver driver;

	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com");
	}

	@Test(priority = 1)
	public void verifyTitle() {

		String actualTitle = driver.getTitle();

		Assert.assertEquals(actualTitle, "Google");
	}

	@Test(priority = 2)
	public void verifySearchBox() {

		boolean result = driver.findElement(By.name("q")).isDisplayed();

		Assert.assertTrue(result);
	}

	@AfterClass
	public void closeBrowser() {
		driver.quit();
	}
}



/*
 * PASSED: GoogleTest.verifySearchBox PASSED: GoogleTest.verifyTitle
 * 
 * =============================================== Default test Tests run: 2,
 * Failures: 0, Skips: 0 ===============================================
 * 
 * 
 * =============================================== Default suite Total tests
 * run: 2, Passes: 2, Failures: 0, Skips: 0
 * ===============================================
 */