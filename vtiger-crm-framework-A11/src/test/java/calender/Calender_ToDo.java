package calender;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Calender_ToDo {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("http://localhost:8888/index.php?action=index&module=Home");
		WebElement username = driver.findElement(By.name("user_name"));
		WebElement password = driver.findElement(By.name("user_password"));

		username.sendKeys("admin");
		password.sendKeys("manager");

		driver.findElement(By.id("submitButton")).click();

		driver.findElement(By.id("submitButton")).click();

		driver.findElement(By.partialLinkText("Calendar")).click();

		//driver.findElement(By.xpath("//*[@id=\'mnuTab\']/form/table/tbody/tr[2]/td[1]/table/tbody/tr/td")).click();
		
		
		
		

	}

}
