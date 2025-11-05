package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class FlightBooking {

	public static void main(String[] args) {
System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\LENOVO\\\\OneDrive\\\\Desktop\\\\Selenium Drivers\\\\chromedriver-win32\\\\chromedriver.exe");
        
		WebDriver driver=new ChromeDriver();
		
		driver.get("https://in.musafir.com/");
		driver.manage().window().maximize();	
		
		WebElement flights=driver.findElement(By.xpath("//*[@id=\"build\"]/fieldset[1]/ul[1]/li[2]/label"));
		flights.click();
		WebElement oneWay=driver.findElement(By.xpath("//*[@id=\"build\"]/fieldset[1]/ul[2]/li[2]/label"));
		oneWay.click();
		
		WebElement from=driver.findElement(By.xpath("//*[@id=\"build\"]/fieldset[3]/input"));
		from.click();
		from.sendKeys("Kochi, India (COK)");
		
		WebElement to=driver.findElement(By.xpath("//*[@id=\"build\"]/fieldset[4]/input"));
		to.click();
		to.sendKeys("Mumbai, India (BOM)");
		
		WebElement leaveOn=driver.findElement(By.xpath("//*[@id=\"build\"]/fieldset[10]/input"));
		leaveOn.click();
		
		WebElement date=driver.findElement(By.xpath("//*[@id=\"calendar\"]/div/ul[2]/li[5]"));
		date.click();

	}

}
