//Login functionality in selenium webdriver using TDD.

package Maven_basics;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public class AutomationExercise {
	public static void main(String[] args) {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.automationexercise.com/");
		
		driver.findElement(By.linkText("Signup / Login")).click();
		driver.findElement(By.name("email")).sendKeys("bhanuprasadpg41@gmail.com");
		driver.findElement(By.name("password")).sendKeys("12345");
		driver.findElement(By.cssSelector(".btn-default")).click();
		System.out.println("login Sucessfull");
		
		//driver.findElement(By.linkText("/delete_account")).click();
		System.out.println("Account deleted");
		//driver.close();
	}
}


