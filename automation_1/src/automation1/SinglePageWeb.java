package automation1;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class SinglePageWeb {

	

	public static void main(String[] args) throws InterruptedException {
		
//		WebDriver driver = new ChromeDriver();
//		driver.get("https://testingbaba.com/old");
//		driver.manage().window().maximize();
//		Thread.sleep(2000);
//		driver.findElement(By.xpath("//*[@id=\"myModal2\"]/div/div/div[1]/button")).click();
//		driver.findElement(By.xpath("//*[@id=\"navbarSupportedContent\"]/ul/li[5]/a")).click();
//		driver.findElement(By.xpath("/html/body/div[2]/div/div[1]/div/div[1]/div[1]/h2/button")).click();
//		driver.findElement(By.xpath("/html/body/div[2]/div/div[1]/div/div[1]/div[2]/div/div/a[1]")).click();
//		driver.findElement(By.xpath("//*[@id=\"fullname1\"]")).sendKeys("aman");
//		driver.findElement(By.xpath("//*[@id=\"fullemail1\"]")).sendKeys("aman123@gmail.com");
//		driver.findElement(By.xpath("/html/body/div[2]/div/div[2]/div/div/div[1]/div/div[1]/form/textarea[1]")).sendKeys("baheri,bareilly,london");
//		driver.findElement(By.xpath("//*[@id=\"paddresh1\"]")).sendKeys("baheri,bareilly,london");
//		driver.findElement(By.xpath("//*[@id=\"tab_1\"]/div/div[1]/form/input[3]")).click();
//		
//		
//		List<WebElement> list =driver.findElements(By.xpath("//*[@id=\"tab_1\"]/div/div[2]"));
//		
//		for(int i=0; i<list.size(); i++)
//		{
//			System.out.println(list.get(i).getText());
//		}
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.makemytrip.com/");
		driver.manage().window().maximize();
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[@data-cy=\"closeModal\"]")).click();
		
		Thread.sleep(5000);
		driver.findElement(By.xpath("//span[text()=\"From\"]")).click();
		WebElement input = driver.findElement(By.xpath("//input[@placeholder='From']"));
		input.sendKeys("goa");
		Thread.sleep(2000);
		input.sendKeys(Keys.ARROW_DOWN);
		input.sendKeys(Keys.ENTER);
		
		
		
		

	}

}
