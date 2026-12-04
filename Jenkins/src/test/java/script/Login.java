package script;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

import FileUlitility.FileUtility;

public class Login {
	public FileUtility flib=new FileUtility();
@Test
public void readData() throws IOException {
	
	
	
	WebDriver driver=null;
	String Browser=System.getProperty("browser");
	if(Browser.equalsIgnoreCase("chrome")) {
		driver=new ChromeDriver();
	}
	driver.get(System.getProperty("url"));
	
	
	String URL=flib.getDataFromPropertiesFile("url");
	String USERNAME=flib.getDataFromPropertiesFile("username");
	String PASSWORD=flib.getDataFromPropertiesFile("password");
}
}
