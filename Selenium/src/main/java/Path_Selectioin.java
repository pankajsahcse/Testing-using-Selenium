import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Path_Selectioin {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.get("https://www.saucedemo.com/");

		WebElement username = driver.findElement(By.xpath("//*[@id=\"user-name\"]"));
		username.sendKeys("visual_use");

		WebElement password = driver.findElement(By.name("password"));
		password.sendKeys("secret_sauce");

		WebElement submitBtn = driver.findElement(By.id("login-button"));
		submitBtn.submit();

//		String errMess = driver.findElement(By.cssSelector("[data-test='error']")).getText();

		String errMess = driver.findElement(By.xpath("//*[@id=\"login_button_container\"]/div/form/div[3]/h3"))
				.getText();

		String myMess = "Epic sadface: Username and password do not match any user in this service";

		System.out.println("Actual: [" + errMess + "]");
		System.out.println("Expected: [" + myMess + "]");

		System.out.println(errMess.equals(myMess));

	}

}
