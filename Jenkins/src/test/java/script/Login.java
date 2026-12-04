package script;

import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import FileUlitility.FileUtility;

public class Login {
	public FileUtility flib=new FileUtility();
@Test
public void readData() throws IOException {
	
	
	String Browser=System.getProperty("browser");
	String Url=System.getProperty("url");
	String UN=System.getProperty("username");
	String PWD=System.getProperty("password");
	System.out.println(Browser);
	System.out.println(Url);
	System.out.println(UN);
	System.out.println(PWD);
	WebDriver driver=null;

	if(Browser.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();
	}
	driver.get(Url);
	driver.findElement(By.name("user_name")).sendKeys(UN);
		driver.findElement(By.name("user_password")).sendKeys(PWD);
		driver.findElement(By.id("submitButton")).click();
		driver.quit();
	
	
	
}
}
