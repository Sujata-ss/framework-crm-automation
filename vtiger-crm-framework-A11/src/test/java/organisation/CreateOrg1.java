package organisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class CreateOrg1 {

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

		// 2 Website → fill before save
		driver.findElement(By.name("website")).sendKeys("www." + orgName.toLowerCase() + ".com");

		// 3 EMPLOYEES
		String empName = "Emp_" + (int) (Math.random() * 10000);
		driver.findElement(By.name("employees")).sendKeys(empName);

		// 4industry typr dd
		WebElement IndustryType = driver.findElement(By.name("industry"));
		// Create Select object
		Select select = new Select(IndustryType);
		// Example 1: Select by visible text
		select.selectByVisibleText("Environmental");

		// Save

		driver.findElement(By.xpath("//input[@value='  Save  ']")).click();

	}

}
