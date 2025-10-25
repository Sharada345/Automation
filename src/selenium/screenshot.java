package selenium;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class screenshot {

	public static void main(String[] args) throws IOException {
		WebDriver driver=new EdgeDriver();
		driver.get("https://www.amazon.in/");
		driver.manage().window().maximize();
		
		TakesScreenshot TS=(TakesScreenshot)driver;
		File Homepgae=TS.getScreenshotAs(OutputType.FILE);
		File HomeTarget=new File("C:\\Users\\Admin\\eclipse-workspace\\Automation\\Screenshot\\Amazon.png");
		FileUtils.copyFile(Homepgae, HomeTarget);  
		
		
		

	}

}
