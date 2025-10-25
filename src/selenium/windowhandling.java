package selenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class windowhandling {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver(); 
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.findElement(By.className("wikipedia-search-input")).sendKeys("Selenium");
		driver.findElement(By.className("wikipedia-search-button")).click();
		
		driver.findElement(By.linkText("Selenium")).click();
		driver.findElement(By.partialLinkText(" in biology")).click();
		driver.findElement(By.partialLinkText(" (software)")).click();
		
	    Set<String> windowid = driver.getWindowHandles();
	    for(String win :windowid)
	    {      
	    	String Title = driver.switchTo().window(win).getTitle();
	    	if(Title.equals("Selenium (software) - Wikipedia"))
	    	{
	    	
	    		driver.findElement(By.xpath("//*[@id=\"ca-talk\"]/a/span")).click();
	    	}
	    	if(Title.equals("Selenium in biology - Wikipedia"))
	    	{
	    		driver.findElement(By.xpath("//*[@id=\"ca-history\"]/a/span")).click();
	    	}
	    	
	    	if(Title.equals("Selenium - Wikipedia"))
	    	{
	    		driver.findElement(By.xpath("//*[@id=\"ca-edit\"]/a/span")).click();
	    	}
	    }
	    
		
      
	}

}
