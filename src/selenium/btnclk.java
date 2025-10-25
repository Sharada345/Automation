package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class btnclk {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		Thread.sleep(3000);
		driver.manage().window().maximize();
		driver.findElement(By.className("btn btn-default")).click();
	}

}
