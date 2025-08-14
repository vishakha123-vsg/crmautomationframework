package Java_Script_2;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Execute_Script {
	@Test
	public void ExecuteJavaScriptTest() throws InterruptedException {
	WebDriver driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	
	driver.get("https://www.facebook.com/");
	
	JavascriptExecutor jse=(JavascriptExecutor)driver;
jse.executeScript("Window.location='https://www.facebook.com';")	;
//	jse.executeScript("Window.location='https://www.facebook.com/';");
  WebElement email=  driver.findElement(By.id("email"));
  jse.executeScript("arguments[0].value=arguments[1]",email,"admin");
  
 jse.executeScript("document.getElementById('pass').value='admin@123';");
 
   WebElement lognBtn=  driver.findElement(By.name("login"));
   jse.executeScript("arguments[0].click()",lognBtn);
 
  // jse.executeScript("document.getElementsByName('login').click();");
   
   Thread.sleep(2000);
   driver.quit();
   
	}
       
}
