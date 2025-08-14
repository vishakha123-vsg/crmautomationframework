package TakeScreenshot;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;
import org.testng.annotations.Test;

@Test
public class Zomato_SS {
	public void SSTest() throws IOException, InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		
		driver.get("https://www.zomato.com/ncr");
		TakesScreenshot sh=(TakesScreenshot)driver;
	File source=	sh.getScreenshotAs(OutputType.FILE);
	File Destination=new File("C:\\Users\\AIPL\\eclipse-workspace\\MockTest\\src\\test\\java\\TakeScreenshot\\SS1.png");
  	org.openqa.selenium.io.FileHandler.copy(source, Destination);
  	
  	driver.get("https://www.instagram.com/");
  	TakesScreenshot sh1=(TakesScreenshot)driver;
   File  source1= sh1.getScreenshotAs(OutputType.FILE);
   File Destination1=new File("C:\\Users\\AIPL\\eclipse-workspace\\MockTest\\src\\test\\java\\TakeScreenshot\\SS2.png");
   FileHandler.copy(source1, Destination1);
  	
  	Thread.sleep(2000);
  	driver.quit();
  	
  	
		
	}

}
