package Outputstream;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Scroll {
	public static void main(String[] args) throws Exception {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver =  new ChromeDriver();
		driver.get("https://www.amazon.in/");
		Thread.sleep(2000);
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
		WebElement down = driver.findElement(By.xpath("//a[text()='Privacy Notice']"));
		WebElement user = driver.findElement(By.xpath("//input[@type='text']"));
		WebElement up = driver.findElement(By.xpath("//h2[contains(text(),'Up to 75')]"));
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].setAttribute('value','samsung')", user);		
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView(false)", down);
		Thread.sleep(2000);
		js.executeScript("arguments[0].scrollIntoView(false)", up);
		
		Thread.sleep(2000);
		driver.close();
		
		
		
		
	}

}
