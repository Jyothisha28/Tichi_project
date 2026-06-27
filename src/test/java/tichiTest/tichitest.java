package tichiTest;

import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.io.FileHandler;

public class tichitest {
	public static void main(String[] args) throws IOException, InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.manage().window().maximize();
		driver.get("https://tichi-app-webapp-stage.web.app\r\n");
		WebElement signbtn = driver.findElement(By.xpath("//button[text()='Sign In']"));
		signbtn.click();
		WebElement emailtxt = driver.findElement(By.xpath("//input[@id='email']"));
		emailtxt.sendKeys("jyothisha2831@gmail.com");
		WebElement submitbyn = driver.findElement(By.xpath("//button[text()='Continue']"));
		submitbyn.click();
		WebElement passwordtxt = driver.findElement(By.xpath("//input[@id='password']"));
		passwordtxt.sendKeys("Jyothisa@2831");
		WebElement loginbtn = driver.findElement(By.xpath("//button[text()='Login']"));
		loginbtn.click();
		Thread.sleep(2000);
	
	}

}
