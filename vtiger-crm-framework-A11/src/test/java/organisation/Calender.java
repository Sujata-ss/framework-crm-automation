package organisation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Calender {

	public static void main(String[] args) throws InterruptedException {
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

		driver.findElement(By.partialLinkText("Calendar")).click();

		driver.findElement(By.xpath("//*[@id=\'mnuTab\']/form/table/tbody/tr[2]/td[1]/table/tbody/tr/td")).click();

		// Add

		driver.findElement(By.xpath("//*[@id=\'addcall\']")).click();
		// // Locate the dropdown (Industry field)
		WebElement EventType = driver.findElement(By.name("activitytype"));
		// Create Select object
		Select select = new Select(EventType);
		// Example 1: Select by visible text
		select.selectByVisibleText("Meeting");

		// EventName
		driver.findElement(By.xpath("//input[@ name='subject']")).sendKeys("Client Meeting");

		// description

		driver.findElement(By.xpath("//textarea[@name='description']"))
				.sendKeys("Meeting with client to discuss project requirements and clarify scope");

		// location

		driver.findElement(By.xpath("//input[@name='location']")).sendKeys("Delhi");

		// status

		WebElement Status = driver.findElement(By.xpath("//select[@name='eventstatus']"));
		Select select1 = new Select(Status);
		select1.selectByVisibleText("Not Held");

		// Assigned To

		// WebElement UserRadio =driver.findElement();)

		// Priority

		WebElement Priority = driver.findElement(By.xpath("//select[@id='taskpriority']"));
		Select select2 = new Select(Priority);
		select2.selectByVisibleText("Low");

		// Notification

		WebElement sendnotify = driver.findElement(By.name("sendnotification"));
		// Select CheckBox
		sendnotify.click();

		System.out.println("Send Notification: " + sendnotify.isSelected());
		// Event Start At
		// Event End Date & Time
		driver.findElement(By.id("jscal_field_date_start")).clear();
		driver.findElement(By.id("jscal_field_date_start")).sendKeys("2025-08-30");

		WebElement hr = driver.findElement(By.id("starthr"));
		Select select3 = new Select(hr);
		select3.selectByVisibleText("10");

		WebElement min = driver.findElement(By.id("startmin"));
		Select select4 = new Select(min);
		select4.selectByVisibleText("50");

		WebElement fmt = driver.findElement(By.id("startfmt"));
		Select select5 = new Select(fmt);
		select5.selectByVisibleText("PM");

		// Event End Date & Time
		driver.findElement(By.id("jscal_field_due_date")).clear();
		driver.findElement(By.id("jscal_field_due_date")).sendKeys("2025-08-30");

		Select endHour = new Select(driver.findElement(By.name("endhr")));
		endHour.selectByVisibleText("09");
		Select endMin = new Select(driver.findElement(By.name("endmin")));
		endMin.selectByVisibleText("10");
		Select endAmPm = new Select(driver.findElement(By.name("endfmt")));
		endAmPm.selectByVisibleText("PM");
		Thread.sleep(10);

		// Click on Invite tab
		driver.findElement(By.xpath("//a[text()='Invite']")).click();

		// Select a user from Available Users (example: first option)
		WebElement availableUser = driver.findElement(By.xpath("//select[@name='availableUsers']/option[1]"));
		availableUser.click();

		// Click Add >>
		driver.findElement(By.xpath("//input[@value='Add >>']")).click();
		
        // Repeat Tab
        // =======================
        driver.findElement(By.xpath("//a[text()='Repeat']")).click();
        driver.findElement(By.name("repeat")).click();
        new Select(driver.findElement(By.name("repeat_frequency"))).selectByVisibleText("Daily");

        // =======================
        // Related To Tab
        // =======================
        driver.findElement(By.xpath("//a[text()='Related To']")).click();
        new Select(driver.findElement(By.name("parent_type"))).selectByVisibleText("Contacts");
        driver.findElement(By.name("parent_name")).sendKeys("Test Contact");

        // =======================
        // Save the Event
        // =======================
        driver.findElement(By.name("button")).click();



	}

}
