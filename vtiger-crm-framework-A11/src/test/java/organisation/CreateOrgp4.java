package organisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateOrgp4 {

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
		driver.findElement(By.name("otherphone"))
	      .sendKeys("9" + (long)(Math.random() * 1000000000L));
		
		//Annual Revenue
		
		driver.findElement(By.name("annual_revenue")).sendKeys("10"+(long)(Math.random()*1000L));
		
		//Notify Owner
		
		driver.findElement(By.name("notify_owner")).click();
		//clear()
		
		


	}

}
