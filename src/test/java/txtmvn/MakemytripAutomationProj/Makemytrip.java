package txtmvn.MakemytripAutomationProj;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class Makemytrip {

	WebDriver driver;
	
	public static void dateMonthYear() {
		
	}
	
	@Test
	public void makemyTrip() throws InterruptedException {
		driver =  new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.makemytrip.com/");
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(5));
		
		//close the dialog
		driver.findElement(By.xpath("//span[@class='commonModal__close']")).click();
		
		Thread.sleep(3000);
		
		//click on hotel tab
		driver.findElement(By.xpath("//span[contains(@class,'chNavIcon appendBottom2 chSprite chHot')]")).click();
		
		//click city as dubai
		driver.findElement(By.xpath("//div[@class='hsw_inputBox selectHtlCity']")).click();
		
		Thread.sleep(2000);
		
		driver.findElement(By.xpath("//input[@aria-controls=\"react-autowhatever-1\"]")).sendKeys("delhi");
		
		int i = 0;
		
		while(i<5) {
			driver.findElement(By.xpath("//input[@placeholder=\"Where do you want to stay?\"]")).sendKeys(Keys.DOWN);
			i++;
		}
		
		driver.findElement(By.xpath("//input[@placeholder=\\\"Where do you want to stay?\\\"]")).sendKeys(Keys.ENTER);
	}
}
