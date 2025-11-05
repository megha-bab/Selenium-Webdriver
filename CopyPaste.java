package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class CopyPaste {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\LENOVO\\\\OneDrive\\\\Desktop\\\\Selenium Drivers\\\\chromedriver-win32\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://demoqa.com/text-box");
		Thread.sleep(2000);

		driver.manage().window().maximize();
		
		WebElement fullName=driver.findElement(By.id("userName"));
		fullName.sendKeys("Megha");
		
		//Enter the Email
		WebElement email=driver.findElement(By.id("userEmail"));
		email.sendKeys("meghaguruvayur@gmail.com");
		
		WebElement currentAddress=driver.findElement(By.id("currentAddress"));
		currentAddress.sendKeys("Kakkanad, Kochi");
		
		currentAddress.sendKeys(Keys.CONTROL + "a");
		Thread.sleep(2000);
		currentAddress.sendKeys(Keys.CONTROL + "c");
		Thread.sleep(2000);
		
		WebElement permanentAddress=driver.findElement(By.id("permanentAddress"));
		permanentAddress.sendKeys(Keys.CONTROL+"V");
		Thread.sleep(2000);

				
	}

}
