package automation1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class RadioBtnDemo {

	public static void main(String[] args) throws InterruptedException {

		WebDriver driver = new ChromeDriver();
		driver.get("https://www.singaporeair.com/en_UK/in/home#/book/bookflight");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		
		driver.findElement(By.xpath("//input[@value=\"bookFlight\"]")).click();
		driver.findElement(By.xpath("//label[@for=\"redeemFlights\"]")).click();
		
		
		System.out.println(driver.findElement(By.xpath("//input[@value=\"bookFlight\"]")).isSelected());
	    System.out.println(driver.findElement(By.xpath("//label[@for=\"redeemFlights\"]")).isSelected());	
		
	}
}
