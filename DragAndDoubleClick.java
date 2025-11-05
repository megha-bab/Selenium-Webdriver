package pack;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDoubleClick {

	public static void main(String[] args) {
		System.setProperty("webdriver.chrome.driver","C:\\\\Users\\\\LENOVO\\\\OneDrive\\\\Desktop\\\\Selenium Drivers\\\\chromedriver-win32\\\\chromedriver.exe");
        
		WebDriver driver=new ChromeDriver();
		Actions act=new Actions(driver);

		driver.get("https://webdriveruniversity.com/Actions/index.html");
		driver.manage().window().maximize();	
		
		//WebElement electronics=driver.findElement(By.linkText("Computers"));
		WebElement from=driver.findElement(By.xpath("//*[@id=\"draggable\"]/p/b"));	
		WebElement to=driver.findElement(By.xpath("//*[@id=\"droppable\"]/p"));		
		act.dragAndDrop(from, to).build().perform();     

		WebElement doublec=driver.findElement(By.xpath("//*[@id=\"double-click\"]/h2"));
		act.doubleClick(doublec).build().perform();		
	}

}
