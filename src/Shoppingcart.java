import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Shoppingcart {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
		String[] phone= {"iphone X","Samsung","Blackberry","Nokia"};
		driver.get("http://www.rahulshettyacademy.com/loginpagePractise");
		driver.manage().window().maximize();
		driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
		driver.findElement(By.xpath("//div/input[@type='password']")).sendKeys("learning");
		driver.findElement(By.id("usertype")).click();
		driver.findElement(By.xpath("//div/input[@type='submit']")).click();
		//driver.switchTo().alert().accept();
		List<WebElement> kart = driver.findElements(By.xpath("//div[@class='card-body']"));
		System.out.println(kart);
		int i;
		for(i=0;i<kart.size();i++)
		{
			
			String[] product=kart.get(i).getText().split("\n");
		String s = product[0].trim();
		List<String> p=Arrays.asList(phone);
			
			//System.out.println(product);          
			
			if(p.contains(s))
			{
				driver.findElement(By.xpath("//div/button[@class='btn-info']")).click();
			}
		}
		
		
		
	}

}
