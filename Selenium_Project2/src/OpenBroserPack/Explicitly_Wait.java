package OpenBroserPack;

import java.time.Duration;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Explicitly_Wait {

	public static void main(String[] args) throws InterruptedException {
	
	System.setProperty("webdriver,chrome,driver", "C:\\Software\\Selenium Software\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");
    WebDriver driver=new ChromeDriver();//tata
	driver.manage().window().maximize();
	//below one is implicitlywait
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	driver.get("http://127.0.0.1/orangehrm-2.5.0.2/login.php");
	driver.findElement(By.xpath("//input[@ name=\"txtUserName\" ]")).sendKeys("selenium");
	driver.findElement(By.xpath("//input[@ name=\"txtPassword\" ]")).sendKeys("selenium");
	driver.findElement(By.xpath("//input[@ type=\"Submit\"]")).click();
	driver.navigate().to("https://www.google.com/");
	driver.navigate().back();

	WebElement w=driver.findElement(By.xpath("//span[text()='Help']"));
	Actions a=new Actions(driver); //Mouse over action
	a.moveToElement(w).perform();
	driver.findElement(By.xpath("//span[ text()='Help Contents']")).click(); // Open First window.
	
	a.moveToElement(w).perform();
	driver.findElement(By.xpath("//span[text()='Support']")).click(); // Open second window.
	
	a.moveToElement(w).perform();
	driver.findElement(By.xpath("//span[ text()='Forum']")).click(); // dOpen third window.
	
	a.moveToElement(w).perform();
	driver.findElement(By.xpath("//span[ text()='Blog']")).click(); // Open forth window.
	Set<String> allwindows=driver.getWindowHandles();
	
	ArrayList<String> array=new ArrayList<String>(allwindows);
	System.out.println(array.size());// we will know number of windows are open
	driver.switchTo().window(array.get(0));// driver moved to Parent window.
	driver.switchTo().window(array.get(1));// driver moved to first window.
	driver.switchTo().window(array.get(2));// driver moved to second window.
	driver.switchTo().window(array.get(3));// driver moved to third window.
	driver.switchTo().window(array.get(4));// driver moved to forth window.
	
	//driver.quit(); //Close entair browser.
	}

}
