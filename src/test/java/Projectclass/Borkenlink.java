package Projectclass;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.Iterator;
import java.util.List;

import org.apache.hc.client5.http.impl.classic.MainClientExec;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Borkenlink{
	
 		public static Borkenlink b = null;
		private Borkenlink() {}
		public static Borkenlink method() {
		if(b == null) {
		b = new Borkenlink();
		}
		return b;
		}
		
	public void brokenlink() {
	WebDriverManager.chromedriver().setup();
	WebDriver driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("https://www.flipkart.com");
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	List<WebElement> links = driver.findElements(By.tagName("link"));
	Iterator<WebElement> it = links.iterator();
	while(it.hasNext()) {
	WebElement next = it.next();
	String href = next.getAttribute("href");
	if(href.isEmpty()||href==null) {
	System.out.println("Given link is empty or null");
	}
	else {
	try {
	HttpURLConnection http = (HttpURLConnection)(new URL(href).openConnection());
	http.setRequestMethod("HEAD");
	http.connect();
	int responseCode = http.getResponseCode();
	if(responseCode == 200) {
	System.out.println("Given link is not a broken link:"+href);
	}else {
	System.out.println("Given link is a broken link:"+href);
	}
	} catch (MalformedURLException e) {
	e.printStackTrace();
	} catch (IOException e) {
	e.printStackTrace();
	}
	}
	}}
	
public static void main(String[] args) {
//	  brokenlink();
	
	
		Borkenlink d = method();
		Borkenlink e =method();
		System.out.println(System.identityHashCode(d));  
		System.out.println(System.identityHashCode(e));
//		
	}

	
	
}	

