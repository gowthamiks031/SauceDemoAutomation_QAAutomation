package launchingbrowser;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LaunchingBrowser {
	public static void main(String[] args) throws InterruptedException {
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.saucedemo.com/");
	driver.manage().window().maximize();
	Thread.sleep(3000);
	driver.findElement(By.name("user-name")).sendKeys("standard_user");
	driver.findElement(By.name("password")).sendKeys("secret_sauce");
	driver.findElement(By.name("login-button")).click();
	Thread.sleep(3000);

	String logo=driver.findElement(By.xpath("//div[text()='Swag Labs']")).getText();
	
	if(logo.equals("Swag Labs"))
	{
		System.out.println("Login is successful");
	}
	else
	{
		System.out.println("Login is not successful");
	}
	driver.close();
	}
	

}
