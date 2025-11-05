package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Alert {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\LENOVO\\\\OneDrive\\\\Desktop\\\\Selenium Drivers\\\\chromedriver-win32\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		
		String url = "https://demoqa.com/alerts";
		driver.get(url);
		driver.manage().window().maximize();
		Thread.sleep(2000);	

		WebElement clickme1=driver.findElement(By.xpath("//*[@id=\"alertButton\"]"));
		clickme1.click();
		Thread.sleep(2000);	
		driver.switchTo().alert().accept();
		
		//confirm popup
		WebElement clickme3=driver.findElement(By.id("confirmButton"));
		clickme3.click();
		Thread.sleep(2000);
		driver.switchTo().alert().dismiss();
		Thread.sleep(2000);
		
		//prompt box
		WebElement clickme4=driver.findElement(By.xpath("//*[@id=\"promtButton\"]"));
		clickme4.click();
		Thread.sleep(2000);

		driver.switchTo().alert().sendKeys("megha");
		driver.switchTo().alert().accept();
		
		//Alert promptobj

	}

}
