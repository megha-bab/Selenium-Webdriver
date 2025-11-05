package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class BasicJava {

	public static void main(String[] args) throws InterruptedException {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\LENOVO\\\\OneDrive\\\\Desktop\\\\Selenium Drivers\\\\chromedriver-win32\\\\chromedriver.exe");
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
		Thread.sleep(2000);
		
		//driver.findElement(By.id("user-name")).click();
		//driver.findElement(By.id("user-name")).sendKeys("standard_user");
		//Thread.sleep(2000);
		
		WebElement user=driver.findElement(By.id("user-name"));
		user.click();
		user.sendKeys("standard_user");
		
		//driver.findElement(By.xpath("//*[@id=\"password\"]")).click();
		//driver.findElement(By.xpath("//*[@id=\"password\"]")).sendKeys("secret_sauce");
		//Thread.sleep(2000);
		
		WebElement pass=driver.findElement(By.xpath("//*[@id=\"password\"]"));
		pass.click();
		pass.sendKeys("secret_sauce");
		
		
		driver.findElement(By.name("login-button")).click();
		
		WebElement addtocart=driver.findElement(By.id("add-to-cart-sauce-labs-backpack"));
		addtocart.click();
		
		WebElement cart=driver.findElement(By.xpath("//*[@id=\"shopping_cart_container\"]/a"));
		cart.click();
		
		WebElement checkout=driver.findElement(By.id("checkout"));
		checkout.click();
		
		WebElement firstname=driver.findElement(By.id("first-name"));
		firstname.click();
		firstname.sendKeys("Megha");
		
		WebElement lastname=driver.findElement(By.id("last-name"));
		lastname.click();
		lastname.sendKeys("Bab");
		
		WebElement zip=driver.findElement(By.id("postal-code"));
		zip.click();
		zip.sendKeys("123765");
		
		WebElement continues=driver.findElement(By.id("continue"));
		continues.click();
		
		WebElement finish=driver.findElement(By.id("finish"));
		finish.click();
}
}