package Outputstream;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.devtools.v112.indexeddb.model.Key;

import io.github.bonigarcia.wdm.WebDriverManager;
import io.netty.util.ByteProcessor.IndexOfProcessor;

public class WindowsHandeling {
	public static void main(String[] args)throws Exception {
//		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		Robot ky = new Robot();
//		driver.get("https://www.flipkart.com/");
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("samsung",Keys.ENTER);
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[1]")).click();
//		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[2]")).click();
//		driver.findElement(By.xpath("(//div[@class='KzDlHZ'])[3]")).click();
//		String parent = driver.getWindowHandle();
//		Set<String> allwin = driver.getWindowHandles();
//		Thread.sleep(2000);
//		driver.switchTo().window(parent);
//		for(String x: allwin) {
//			if(!x.equals(parent)) {
//				driver.switchTo().window(x);
//			}
//		}
		
//		System.out.println(parent);
//		System.out.println(allwin);
//		Thread.sleep(2000);
//		List<String> a = new ArrayList<String>(allwin);
//		driver.switchTo().window(a.get(2));		
		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://healthfirst.org/");
		driver.manage().window().maximize();
		
		
		JavascriptExecutor a = (JavascriptExecutor)driver;
		WebElement down = driver.findElement(By.xpath("(//a [@class='btn btn-secondary w-100 mt-auto'])[1]"));
		Thread.sleep(2000);
		a.executeScript("arguments[0].scrollIntoView(false)", down);
	    TakesScreenshot ss = (TakesScreenshot)driver;
	    File src = ss.getScreenshotAs(OutputType.FILE);
	    File des = new File("C:\\Users\\Public\\Pictures");
	    FileUtils.copyFile(src, des);
		
//		Thread.sleep(2000);
//		a.executeScript("arguments[0].click()", down);
//		WebElement down1 = driver.findElement(By.xpath("//div[@class='card-body']"));
//		Thread.sleep(2000);
//		a.executeScript("arguments[0].scrollIntoView(false)", down1);
//		WebElement get = driver.findElement(By.xpath("//span[@class=\"fs-6 d-inline-block\"]"));
//		String text=get.getText();
//		System.out.println(text);
		driver.close();
		

		
	}

	}

