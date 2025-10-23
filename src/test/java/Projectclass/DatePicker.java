package Projectclass;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DatePicker {
	public static void main(String[] args) throws Exception {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demo.automationtesting.in/Datepicker.html");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.findElement(By.id("datepicker2")).click();
		WebElement year = driver.findElement(By.xpath("//select[@title='Change the year']"));
		year.click();
		Thread.sleep(3000);
		Select st = new Select(year);
		st.selectByVisibleText("2020");
		WebElement month = driver.findElement(By.xpath("//select[@title='Change the month']"));
		month.click();
		Thread.sleep(3000);
		Select stm = new Select(month);
		stm.selectByVisibleText("November");
		driver.findElement(By.xpath("//a[@class='dp1760250600000   d5atepick-weekend']"));
		WebElement table = driver.findElement(By.tagName("table"));
		WebElement tbody = table.findElement(By.tagName("tbody"));
		
		
	}
}
