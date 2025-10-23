package Outputstream;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Honeywell {
	
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://aerospace.honeywell.com/");
		driver.manage().window().maximize();
		
		driver.findElement(By.xpath("(//button[text()='Reject All'])[1]")).click();
		driver.findElement(By.xpath("(//a[text()='Sales & Service Partners'])[1]")).click();
		WebElement d = driver.findElement(By.tagName("select"));
		Select a = new Select(d);
		List<WebElement> options = a.getOptions();
		
		
		
		
		
	}
	}
