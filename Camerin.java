package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Camerin {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\LENOVO\\\\OneDrive\\\\Desktop\\\\Selenium Drivers\\\\chromedriver-win32\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.google.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		
		WebElement searchBox=driver.findElement(By.name("q"));
		searchBox.click();
		searchBox.sendKeys("camerinfolks");
		searchBox.submit();
		
		Thread.sleep(3000);
		
		// Click the first search result link
        WebElement firstResult = driver.findElement(By.xpath("//*[@id=\"kp-wp-tab-overview\"]/div[9]/div/div/div/div/div/div/div/div/div/div/div/div[1]/div/span/a/h3"));
        firstResult.click();        
        
		
}
}
