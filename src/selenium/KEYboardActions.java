package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class KEYboardActions {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://text-compare.com");	
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);
		driver.findElement(By.id("inputText1")).sendKeys("Hello World");
		act.keyDown(Keys.CONTROL).sendKeys("A").keyUp(Keys.CONTROL).perform();
		act.keyDown(Keys.CONTROL).sendKeys("C").keyUp(Keys.CONTROL).perform();
		act.keyDown(Keys.TAB).keyUp(Keys.TAB).perform();
		act.keyDown(Keys.CONTROL).sendKeys("V").keyUp(Keys.CONTROL).perform();
		driver.findElement(By.id("compareButton")).click();
		
		
		
		

	}

}
