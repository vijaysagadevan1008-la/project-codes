package Outputstream;

import java.awt.AWTException;
import java.awt.Robot;

import org.apache.commons.math3.ode.events.Action;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Syntax {
	public static void main(String[] args) throws Exception {
		
//launching browser		
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
//locators
		driver.findElement(By.id(null));
		driver.findElement(By.name(null));
		driver.findElement(By.className(null));
		driver.findElement(By.tagName(null));
		driver.findElement(By.xpath(null));
		driver.findElement(By.cssSelector(null));
		driver.findElement(By.linkText(null));
		driver.findElement(By.partialLinkText(null));
		
//actions
		Actions a = new Actions(driver); 
		a.click().perform();
		a.contextClick().perform();
		a.doubleClick().perform();
		a.dragAndDrop(null, null);
		a.moveToElement(null);
		a.sendKeys(args);
		
			
//robot
		Robot r = new Robot();
		r.keyPress(0);
		r.keyRelease(0);
		
//Dropdown
		WebElement dd = driver.findElement(By.tagName("select"));
		Select s = new Select(dd);
		s.selectByIndex(0);
		s.selectByValue(null);
		s.selectByVisibleText(null);
		s.deselectAll();
		s.deselectByIndex(0);
		s.deselectByValue(null);
		s.deselectByVisibleText(null);
		s.getAllSelectedOptions();
		
//webtable
		WebElement table = driver.findElement(By.tagName("table"));
		WebElement tb = table.findElement(By.tagName("tbody"));
		WebElement tr = tb.findElement(By.tagName("tr"));
		WebElement findElement = tr.findElement(By.tagName("td"));
		for(int i=0;i<)
	}

}
