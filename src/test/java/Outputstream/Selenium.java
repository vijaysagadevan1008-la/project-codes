package Outputstream;

import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;


public class Selenium {
public static void main(String[] args) throws Exception {
	  
//	System.setProperty("webdriver.chrome.driver", "C:\\Users\\DELL\\Desktop\\SAKTHI\\Java\\Excel\\target\\chromedriver.exe");
    WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
    
    driver.manage().window().maximize();
    
//    driver.get("https://www.flipkart.com/");
//   WebElement xp = driver.findElement(By.xpath("//span[text()='Login']"));
    Actions a = new Actions(driver);
    Robot b = new Robot();
//    a.moveToElement(xp);
//    Thread.sleep(2000);
//    a.perform();
//    Thread.sleep(2000);
//    
//    driver.switchTo().newWindow(WindowType.TAB);
    driver.get("https://www.facebook.com/");
    Thread.sleep(2000);
    WebElement user = driver.findElement(By.xpath("//input[@type='text']"));
    a.sendKeys(user, "vijay123").perform();
    Thread.sleep(2000);
    a.doubleClick().perform();
    a.contextClick().perform();
    Thread.sleep(2000);
    
    b.keyPress(KeyEvent.VK_DOWN);
    b.keyRelease(KeyEvent.VK_DOWN);
    Thread.sleep(1000);
    b.keyPress(KeyEvent.VK_DOWN);
    b.keyRelease(KeyEvent.VK_DOWN);
    Thread.sleep(1000);
    b.keyPress(KeyEvent.VK_DOWN);
    b.keyRelease(KeyEvent.VK_DOWN);
    Thread.sleep(2000);
    b.keyPress(KeyEvent.VK_ENTER);
    b.keyRelease(KeyEvent.VK_ENTER);
    Thread.sleep(1000);
    b.keyPress(KeyEvent.VK_TAB);
    b.keyRelease(KeyEvent.VK_TAB);
    b.keyPress(KeyEvent.VK_CONTROL);
    b.keyPress(KeyEvent.VK_V);
    b.keyRelease(KeyEvent.VK_CONTROL);
    b.keyRelease(KeyEvent.VK_V);
    Thread.sleep(3000);
//    driver.close();



    
    
    
    
    
    
//    WebElement id = driver.findElement(By.name("q"));
//    id.sendKeys("Redmi Mobiles");
//    Thread.sleep(2000);
//    
//    WebElement text = driver.findElement(By.xpath("//button[@type='submit']"));
//    text.click();
//    Thread.sleep(2000);
//    
//    WebElement lt = driver.findElement(By.partialLinkText("REDMI A3X"));
//    lt.click();
//    Thread.sleep(2000);
    
    
//    driver.get("https://www.amazon.in/");
//    driver.navigate().to("https://www.amazon.in/");
//    Thread.sleep(2000);
//    
//    String c = driver.getPageSource();
//    System.out.println(c);
//    
   
//    
//    String a = driver.getCurrentUrl();
//    System.out.println(a);
//    
//    driver.switchTo().newWindow(WindowType.TAB);
//    driver.navigate().to("https://www.netflix.com/in/");
//    Thread.sleep(2000);
//    
//    String b = driver.getTitle();
//    System.out.println(b);
//    
//    driver.navigate().refresh();
//    Thread.sleep(2000);
//    driver.navigate().back();
//    Thread.sleep(2000);
//    
//    driver.manage().window().minimize();
//    Thread.sleep(2000);
//    
//      driver.quit();
    
    
}
	
	
	
	
	
	
	
	
	
	
}
