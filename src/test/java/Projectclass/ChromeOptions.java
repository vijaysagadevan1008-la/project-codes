package Projectclass;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
//import org.openqa.selenium.chrome.ChromeOptions;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ChromeOptions {

	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
//		ChromeOptions op = new ChromeOptions();
//		op.addArguments("start-maximized");
//		op.addArguments("--headless");
//		op.addArguments("disable-notification");
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.google.com/maps");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));	
		driver.findElement(By.xpath("//input[@role='combobox']")).sendKeys("Chrompet");
		driver.findElement(By.xpath("//div[@data-suggestion-index='1']")).click();
		driver.findElement(By.xpath("//div[text()='Directions']")).click();
		driver.findElement(By.xpath("//input[@aria-label='Choose starting point, or click on the map...']")).click();
		driver.findElement(By.xpath("//span[text()='Your location']")).click();
	}
	}
 