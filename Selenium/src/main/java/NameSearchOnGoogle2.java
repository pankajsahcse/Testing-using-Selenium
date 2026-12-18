import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class NameSearchOnGoogle2 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();
		driver.get("https://google.com");
		
//		WebElement btn = driver.findElement(By.name("q"));
//
//		btn.sendKeys("pankajsahcse");
//		btn.submit();
		
//		WebElement btn = driver.findElement(By.name("q"));
//		btn.sendKeys("pankajsahcse", Keys.ENTER);
		
		driver.findElement(By.name("q")).sendKeys("pankajsahcse", Keys.ENTER);
			

	}

}
