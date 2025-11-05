package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class mousehover {

	public static void main(String[] args) throws InterruptedException {
		
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\LENOVO\\\\OneDrive\\\\Desktop\\\\Selenium Drivers\\\\chromedriver-win32\\\\chromedriver.exe");
        
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://demo.nopcommerce.com/");
		driver.manage().window().maximize();	
		Actions act=new Actions(driver);
		Thread.sleep(2000);
		
		
		WebElement compLink=driver.findElement(By.linkText("Computers"));       //linkText is for link
		//WebElement compLink=driver.findElement(By.xpath(""));
		act.moveToElement(compLink).build().perform();    //moveToElement: mouse hover
		Thread.sleep(1000);
		
	}

}
