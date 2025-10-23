package Outputstream;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

import java.awt.Desktop.Action;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;

import org.apache.commons.compress.compressors.FileNameUtil;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;

public class DragandDrop {
	public static void main(String[] args)throws Exception {
		
		System.setProperty("webdriver.edge.driver", "C:\\Users\\DELL\\Desktop\\SAKTHI\\Java\\Excel\\target\\msedgedriver.exe");
        WebDriver driver = new EdgeDriver();
        driver.manage().window().maximize();
        
        driver.get("https://demo.guru99.com/test/drag_drop.html");
        WebElement drag = driver.findElement(By.xpath("(//a[@class='button button-orange'])[5]"));
        WebElement drop = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
        Actions a = new Actions(driver);
        a.dragAndDrop(drag, drop).perform();
        Thread.sleep(2000);
        
        WebElement draga = driver.findElement(By.xpath("(//a[@class='button button-orange'])[4]"));
        WebElement dropa = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
        Actions b = new Actions(driver);
        b.dragAndDrop(draga, dropa).perform();
        Thread.sleep(2000);
        
        WebElement dragb = driver.findElement(By.xpath("(//a[@class='button button-orange'])[6]"));
        WebElement dropb = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
        Actions c = new Actions(driver);
        c.dragAndDrop(dragb, dropb).perform();
        Thread.sleep(2000);
        
        WebElement dragc = driver.findElement(By.xpath("(//a[@class='button button-orange'])[2]"));
        WebElement dropc = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
        Actions d = new Actions(driver);
        d.dragAndDrop(dragc, dropc).perform();
        
        
        
//     ALERT
        
      
//        driver.get("https://demo.automationtesting.in/Alerts.html");
//        
//        driver.findElement(By.xpath("//a[@class='analystic']")).click();
//        Thread.sleep(2000);
//        driver.findElement(By.xpath("//button[@onclick='alertbox()']")).click();
//        Thread.sleep(2000);
//        Alert b = driver.switchTo().alert();
//        b.accept();
//        
//        driver.findElement(By.xpath("(//a[@class='analystic'])[2]")).click();
//        Thread.sleep(2000);
//        driver.findElement(By.xpath("//button[@onclick='confirmbox()']")).click();
//		Thread.sleep(2000);
//		b.dismiss();
//		
//		driver.findElement(By.xpath("(//a[@class='analystic'])[3]")).click();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//button[@onclick='promptbox()']")).click();
//		b.sendKeys("vijay");
//		String text = b.getText();
//		System.out.println(text);
//		b.accept();
//		
//		TakesScreenshot sc = (TakesScreenshot)driver;
//		File src = sc.getScreenshotAs(OutputType.FILE);
//		File des = new File("C:\\Users\\DELL\\Desktop\\SAKTHI\\Java\\Excel\\target\\alert.png");
//		//FileUtil.copyfile(src,des);
//		FileHandler.copy(src, des);
		
		
		
		
		
		
		
	}}
