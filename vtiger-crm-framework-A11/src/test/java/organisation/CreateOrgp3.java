package organisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateOrgp3 {

	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));

		driver.get("http://localhost:8888/index.php?action=index&module=Home");

		// Login

		WebElement username = driver.findElement(By.name("user_name"));
		WebElement password = driver.findElement(By.name("user_password"));

		username.sendKeys("admin");
		password.sendKeys("manager");

		driver.findElement(By.id("submitButton")).click();

		// 1 Create Organization
		driver.findElement(By.linkText("Organizations")).click();
		driver.findElement(By.cssSelector("img[alt='Create Organization...']")).click();

		String orgName = "HCL_" + (int) (Math.random() * 9999);
		WebElement orgField = driver.findElement(By.name("accountname"));
		orgField.sendKeys(orgName);

		// 2 Phone
		driver.findElement(By.name("phone"))
	      .sendKeys("9" + (long)(Math.random() * 1000000000L));
		
		//Email
		
		driver.findElement(By.name("email1"))
		.sendKeys("user" + (int)(Math.random() * 10000) + "@test.com");

		//Rating
		
		WebElement Type = driver.findElement(By.name("rating"));
		// Create Select object
		Select select = new Select(Type);
		// Example 1: Select by visible text
		select.selectByVisibleText("Project Cancelled");

		

	}

}
