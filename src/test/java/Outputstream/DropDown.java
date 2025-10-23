package Outputstream;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class DropDown {
	public static void main(String[] args) throws Exception {
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
//		driver.get("https://theautomationzone.blogspot.com/2020/07/basic-dropdown.html");
		driver.get("https://www.google.com/");
		
//		WebElement dd = driver.findElement(By.tagName("select"));
//		Select a = new Select(dd);
//		Thread.sleep(2000);
//		a.selectByIndex(9);
//		Thread.sleep(2000);
//		a.selectByValue("GRL");
//		Thread.sleep(2000);
//		a.selectByVisibleText("Madagascar");
// 		
//	    WebElement md = driver.findElement(By.xpath("//select[@id='cars']"));
//	    Select c = new Select(md);
//	    c.selectByIndex(0);
//	    Thread.sleep(2000);
//	    c.selectByValue("saab");
//	    Thread.sleep(2000);
//	    c.selectByVisibleText("Opel");
//	    Thread.sleep(2000);
//	    c.selectByIndex(3);
//		boolean ismul = c.isMultiple();
//		System.out.println(ismul);
		
//		boolean mul = a.isMultiple();
//		System.out.println(mul);
		
		
		
//		List<WebElement> option = c.getOptions();
//		for(int i=0;i<option.size();i++) {
//			String b = option.get(i).getText(); 
//			System.out.println(b);
//		}
		
//		driver.close();
		
		driver.findElement(By.xpath("//textarea[@autocapitalize='off']")).sendKeys("what is java");

		}

}
