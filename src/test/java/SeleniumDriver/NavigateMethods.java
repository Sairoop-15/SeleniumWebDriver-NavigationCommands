package SeleniumDriver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class NavigateMethods {
	
	WebDriver driver;
	String baseUrl = "https://practicetestautomation.com/practice-test-login/";
	String baseBackUrl = "https://google.co.in";
	String baseNavUrl = "https://login.yahoo.com/";
	
	@Test(priority = 0)
	public void NavigateDemo() {
		driver = new ChromeDriver();
		driver.navigate().to(baseUrl);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		driver.quit();
	}
	
	@Test(priority = 1)
	public void NavigateBackDemo() {
		driver = new ChromeDriver();
		driver.get(baseBackUrl);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String title = driver.getTitle();
		System.out.println(title);
		
		driver.navigate().to(baseNavUrl);
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		driver.navigate().back();
		URL = driver.getCurrentUrl();
		System.out.println(URL);
	}
	
	@Test(priority = 2)
	public void refreshMethod() {
		driver = new ChromeDriver();
		driver.get(baseBackUrl);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String title = driver.getTitle();
		System.out.println(title);
		
		driver.navigate().refresh();
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		driver.navigate().refresh();
		URL = driver.getCurrentUrl();
		System.out.println(URL);
	}
	
	@Test(priority = 3)
	public void forwardMethod() {
		driver = new ChromeDriver();
		driver.get(baseBackUrl);
		String URL = driver.getCurrentUrl();
		System.out.println(URL);
		String title = driver.getTitle();
		System.out.println(title);
		
		driver.navigate().to(baseNavUrl);;
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		driver.navigate().back();
		URL = driver.getCurrentUrl();
		System.out.println(URL);
		
		driver.navigate().refresh();
		
		driver.navigate().forward();
		URL = driver.getCurrentUrl();
		System.out.println(URL);
	}
}
