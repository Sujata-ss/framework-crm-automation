package contact;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CreateContactInfo {

	public static void main(String[] args) {

       WebDriver driver= new ChromeDriver();
       driver.manage().window().maximize();
       driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
       
       driver.get("http://localhost:8888/index.php?action=index&module=Home");
       WebElement username =driver.findElement(By.name("user_name"));
       WebElement password =driver.findElement(By.name("user_password"));
       
       username.sendKeys("admin");
       password.sendKeys("manager");
       
       driver.findElement(By.id("submitButton")).click();  
       
       
       // Create Contact
       //(By.xpath("//input[@value='  Save  ']"))
       driver.findElement(By.linkText("Contacts")).click();
       driver.findElement(By.cssSelector("img[alt=\'Create Contact...\']")).click();
       driver.findElement(By.xpath("//input[@name=\'lastname\']")).sendKeys("Mohan");
      // driver.findElements(By.id("department")).sendKeys("");
       
       driver.findElement(By.xpath("//*[@id=\"department\"]")).sendKeys("CS");
       
       
       
       
       driver.findElement(By.xpath("//*[@id=\'email\']")).sendKeys("mohan@gmail.com");
       driver.findElement(By.xpath("//input[@id=\'assistantphone\']")).sendKeys("9876543210");
       driver.findElement(By.xpath("//input[@name=\'reference\']")).click();
       
       
       driver.findElement(By.xpath("//input[@title='Save [Alt+S]']")).click();
      
	}
	

}
