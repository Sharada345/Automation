package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;

public class SLIDER {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		Actions act=new Actions(driver);
		//driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
		WebElement silder1 = driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[1]"));
		act.dragAndDropBy(silder1, -50, 0).perform();
		//dragAndDropBy(webelement source, x offset, y offset)
		//x offset:how many pixels to move horizontally
		//positive value moves to right,negative value moves to left
		//y offset:how  many pixels to move vertically
		//negative to move up,positive moves to down
		WebElement slider2 =  driver.findElement(By.xpath("//*[@id=\"slider-range\"]/span[2]"));
		act.dragAndDropBy(slider2, 200, 0).perform();		
				
	}

}
