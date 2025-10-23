package Outputstream;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Frames {
	public static void main(String[] args) throws Exception{
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		JavascriptExecutor js = (JavascriptExecutor)driver;
		driver.get("https://demo.guru99.com/test/guru99home/");
		WebElement frm = driver.findElement(By.xpath("//h3[text()='Email Submission']"));
		js.executeScript("arguments[0].scrollIntoView(false)", frm);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("vijay@gmail.com");
//		WebElement id = driver.findElement(By.id("a077aa5e"));
		List<WebElement> frame = driver.findElements(By.tagName("iframe"));
		
		for(int i=0;i<frame.size();i++) {
			try {
		driver.switchTo().frame(i);
        driver.findElement(By.xpath("//img[@src='Jmeter720.png']")).click();
			}
			catch(Exception a) {
				System.out.println("image is not available"+i);
			}
			}	
			
			
	}
}
