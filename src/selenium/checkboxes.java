package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class checkboxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new EdgeDriver();
		driver.get("https://demo.guru99.com/test/radio.html");
		driver.manage().window().maximize();
		
		WebElement chkbox1=driver.findElement(By.id("vfb-6-0"));
		
         chkbox1.click();
         Thread.sleep(3000);
         
         WebElement chkbox2=driver.findElement(By.id("vfb-6-1"));
         chkbox2.click();
         
         Thread.sleep(3000);
         WebElement chkbox3 =driver.findElement(By.id("vfb-6-2"));
         chkbox3.click();
	}

}
