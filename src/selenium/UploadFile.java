package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class UploadFile {

	public static void main(String[] args) {
		WebDriver driver=new EdgeDriver();
		driver.get("https://testautomationpractice.blogspot.com");
		driver.manage().window().maximize();
		
		WebElement singlefile =driver.findElement(By.id("singleFileInput"));
		String Filepath ="C:\\Users\\Admin\\Pictures\\Screenshots\\Screenshot (1).png" ;
		
		singlefile.sendKeys(Filepath);
		
		WebElement multifile=driver.findElement(By.id("multipleFilesInput"));
		String Fpath1 ="C:\\Users\\Admin\\Pictures\\Screenshots\\Screenshot (1).png" ;
		String Fpath2="C:\\Users\\Admin\\Pictures\\Screenshots\\Screenshot (2).png";
		
		multifile.sendKeys(Fpath1);
		multifile.sendKeys(Fpath2);
	}

}
