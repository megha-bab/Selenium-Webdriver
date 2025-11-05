package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class UploadingFiles {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\LENOVO\\\\OneDrive\\\\Desktop\\\\Selenium Drivers\\\\chromedriver-win32\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://the-internet.herokuapp.com/upload");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement choose=driver.findElement(By.id("file-upload"));
		choose.sendKeys("C:\\Users\\LENOVO\\OneDrive\\Pictures\\Screenshots\\Screenshot 2025-08-03 215249.png");  //any image right click & copy as path
		Thread.sleep(2000);

		WebElement upload=driver.findElement(By.id("file-submit"));
		upload.click();

	}

}
