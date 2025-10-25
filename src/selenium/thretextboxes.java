package selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.support.ui.Select;

public class thretextboxes {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new EdgeDriver();
		driver.get("https://demo.guru99.com/insurance/v1/register.php");
		driver.manage().window().maximize();
		Thread.sleep(3000);
		driver.findElement(By.name("firstname")).sendKeys("Sharada");
		driver.findElement(By.name("lastname")).sendKeys("Chelu");
		driver.findElement(By.name("phone")).sendKeys("8309294819");
		Select s1=new Select(driver.findElement(By.id("user_dateofbirth_1i")));
		Select s2=new Select(driver.findElement(By.id("user_dateofbirth_2i")));
		Select s3=new Select(driver.findElement(By.id("user_dateofbirth_3i")));
		
		s1.selectByValue("1985");
		Thread.sleep(3000);
		s2.selectByValue("9");
		Thread.sleep(3000);
		s3.selectByValue("6");
		
		WebElement radio1=driver.findElement(By.id("licencetype_t"))	;
		radio1.click();
		
		Select s4=new Select(driver.findElement(By.id("user_licenceperiod")));
		s4.selectByValue("5");
		
		Select s5=new Select(driver.findElement(By.id("user_occupation_id")));
		s4.selectByValue("5");
		
		
		driver.findElement(By.name("street")).sendKeys("Ameeenpur");
		driver.findElement(By.name("city")).sendKeys("Hyderabad");
		driver.findElement(By.name("county")).sendKeys("India");
		//post_code email password
		driver.findElement(By.name("post_code")).sendKeys("502032");
		driver.findElement(By.name("email")).sendKeys("sharadachelu@gmail.com");
		driver.findElement(By.name("password")).sendKeys("***");
		driver.findElement(By.name("c_password")).sendKeys("***");
		driver.findElement(By.name("submit")).click();
		
		driver.findElement(By.name("email")).sendKeys("sharadachelu@gmail.com");
		driver.findElement(By.name("password")).sendKeys("***");
		driver.findElement(By.name("submit")).click();
		
		

	}

}
