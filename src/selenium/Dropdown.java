package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		
		Select sl= new Select(driver.findElement(By.id("user_title")));
		
		//index
		sl.selectByIndex(4);
		Thread.sleep(3000);
		
		//value
		sl.selectByValue("Duke");
		//Visible text
		Thread.sleep(3000);
		
		sl.selectByVisibleText("Father");
		
		

	}

}
