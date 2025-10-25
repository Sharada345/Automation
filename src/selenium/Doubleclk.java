package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclk {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.get("https://demo.guru99.com/test/simple_context_menu.html");
		driver.manage().window().maximize();
		
		WebElement dclk=driver.findElement(By.xpath("//*[@id=\"authentication\"]/button"));
				Actions act=new Actions(driver);
				
				act.doubleClick(dclk).perform();
				
				Thread.sleep(3000);
				driver.switchTo().alert().accept();
				driver.close();

	}

}
