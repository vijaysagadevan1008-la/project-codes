package Outputstream;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class WebTable {
	public static void main(String[] args) {
		WebDriverManager.chromedriver().setup();
		WebDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/web-table-element.php/");
		driver.manage().window().maximize();
		WebElement wt = driver.findElement(By.tagName("table"));
		WebElement tb = wt.findElement(By.tagName("tbody"));
		
		List<WebElement> tr = tb.findElements(By.tagName("tr"));
		for (int i=0;i<tr.size();i++) {
			WebElement row = tr.get(i);
			List<WebElement> td = row.findElements(By.tagName("td"));
			for(int j=0;j<td.size();j++) {
				WebElement data = td.get(j);
				System.out.println(data.getText());
			}
			
		}
		
		driver.close();	
		
		
	}

}
