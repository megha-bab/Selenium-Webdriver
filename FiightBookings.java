package systemtest;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.apache.commons.io.FileUtils;


public class FiightBookings {

	public static void main(String[] args) throws InterruptedException, IOException {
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
		leaveOn.sendKeys("04/11/25");
		
		
		WebElement list=driver.findElement(By.xpath("//*[@id=\"build\"]/fieldset[12]/div[1]/select"));
		Thread.sleep(2000);
		Select obj=new Select(list);
		obj.selectByIndex(1);
		
		WebElement lis=driver.findElement(By.xpath("//*[@id=\"build\"]/fieldset[12]/div[2]/select"));
		Thread.sleep(2000);
		Select ob=new Select(lis);
		ob.selectByIndex(2);

		WebElement find=driver.findElement(By.xpath("//*[@id=\"build\"]/fieldset[14]/a[2]/i"));
		find.click();
		Thread.sleep(2000);
		
		File file1=((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		FileUtils.copyFile(file1,new File("C:\\Users\\LENOVO\\OneDrive\\Pictures\\musafir.png"));
		System.out.println("screenshot saved successfully");
	}
}
