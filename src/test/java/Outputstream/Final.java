package Outputstream;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileOutputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.apache.poi.hssf.usermodel.HSSFCell;
import org.apache.poi.hssf.usermodel.HSSFRow;
import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.property.Parent;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Final {
	public static void main(String[] args) throws Throwable{
		
		WebDriverManager.chromedriver().setup();
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://www.facebook.com/");
//		driver.get("https://www.flipkart.com/");
//		driver.get("https://demo.guru99.com/test/drag_drop.html");
//		driver.get("https://globalsqa.com/demo-site/select-dropdown-menu");
//		driver.get("https://theautomationzone.blogspot.com/2020/07/basic-dropdown.html");
//		driver.get("https://demo.guru99.com/test/web-table-element.php");
//		driver.manage().window().maximize();
		
//		Write & Read Excel
	    File f = new File("C:\\Users\\DELL\\Desktop\\SAKTHI\\Java\\Excel\\target\\Book1.xlsx");
		FileOutputStream write = new FileOutputStream(f);
		HSSFWorkbook book = new HSSFWorkbook();
		HSSFSheet sheet = book.createSheet();
//		HSSFRow row = sheet.createRow(0);
//		HSSFCell cell = row.createCell(0);
		List<String> l = new ArrayList<String>();
		l.add("Vijay");
		l.add("ajay");
		l.add("sujay");
		l.add("bijay");
		for(int i=0;i<l.size();i++) {
			HSSFRow row = sheet.createRow(i);
			HSSFCell cell = row.createCell(i);
			cell.setCellValue(l.get(i));
		}
	    book.write(f);
	    
		
//		Actions a = new Actions(driver);  //actions
//		Robot r = new Robot();            //robot
//		WebElement srch = driver.findElement(By.xpath("//input[@type='text']"));
//		a.sendKeys(srch, "9566184224");
//		Thread.sleep(2000);
//		a.doubleClick().contextClick().perform();
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
//	    Thread.sleep(1000);
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
//	    Thread.sleep(1000);
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
//	    Thread.sleep(1000);
//	    r.keyPress(KeyEvent.VK_ENTER);
//		r.keyRelease(KeyEvent.VK_ENTER);
//		Thread.sleep(1000);
//		r.keyPress(KeyEvent.VK_TAB);
//		r.keyRelease(KeyEvent.VK_TAB);
//		Thread.sleep(2000);
//		r.keyPress(KeyEvent.VK_CONTROL);
//		r.keyPress(KeyEvent.VK_V);
//		r.keyRelease(KeyEvent.VK_CONTROL);
//		r.keyRelease(KeyEvent.VK_V);
		
//		Drag&Drop
//		WebElement drag = driver.findElement(By.xpath("(//a[@class='button button-orange'])[5]"));
//		WebElement drop = driver.findElement(By.xpath("(//li[@class='placeholder'])[1]"));
//		a.dragAndDrop(drag, drop).perform();
		
//		DropDown
//		WebElement dd = driver.findElement(By.tagName("select"));
//		Select s = new Select(dd);
//		s.selectByIndex(21);
//		Thread.sleep(2000);
//		s.selectByValue("EGY");
//		Thread.sleep(2000);
//		s.selectByVisibleText("Italy");
//		Thread.sleep(2000);
//		List<WebElement> options = s.getOptions();
//	    for(int i=options.size()-1;i>0;i--) {
//	    	String b = options.get(i).getText();
//	    	System.out.println(b);
//	    }
		
//		WebElement md = driver.findElement(By.xpath("//select[@id='cars']"));
//		Select s1 = new Select(md);
//		s1.selectByIndex(0);
//		s1.selectByIndex(1);
//		s1.selectByIndex(2);
//		s1.selectByIndex(3);
//		s1.deselectByIndex(1);
//		List<WebElement> aso = s1.getAllSelectedOptions();
//		for(WebElement x: aso) {
//			System.out.println(x.getText());
//		}
		
//		WebTable
//		WebElement table = driver.findElement(By.tagName("table"));
//		WebElement tb = table.findElement(By.tagName("tbody"));
//		List<WebElement> tr = tb.findElements(By.tagName("tr"));
//		for(int i=0;i<tr.size();i++) {
//			WebElement row = tr.get(i);
//			List<WebElement> td = row.findElements(By.tagName("td"));
//			for(int j=0;j<td.size();j++) {
//				WebElement data = td.get(j);
//				System.out.println(data.getText());
//			}
//		}
		
//		WindowsHandling
//		driver.findElement(By.xpath("//input[@type='text']")).sendKeys("samsung");
//		driver.findElement(By.xpath("//button[@type='submit']")).click();
//		driver.findElement(By.xpath("(//div[contains(text(),'Galaxy')])[1]")).click();
//		driver.findElement(By.xpath("(//div[contains(text(),'Galaxy')])[3]")).click();
//		driver.findElement(By.xpath("(//div[contains(text(),'Galaxy')])[7]")).click();
//        String prnt = driver.getWindowHandle();
//        System.out.println(prnt);
//        Thread.sleep(2000);
//        driver.switchTo().window(prnt);
        
//        Set<String> allwin = driver.getWindowHandles();
//	    System.out.println(allwin);
//	    List<String> aw = new ArrayList<String>(allwin);
//	    Thread.sleep(2000);
//	    driver.switchTo().window(prnt);
//	    Thread.sleep(2000);
//	    driver.switchTo().window(aw.get(1));
		
//		Screenshot 
//		TakesScreenshot ts = (TakesScreenshot)driver;
//	    File src= ts.getScreenshotAs(OutputType.FILE);
//	    File des= new File("C:\\Users\\DELL\\Desktop\\Java\\.png");
//	    FileUtils.copyFile(src, des);
		
		
		
		
		
		
		
		
		
		
		
//		Thread.sleep(2000);
//		driver.quit();
	}

}
