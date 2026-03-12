import java.util.ArrayList;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LaunchBrowser {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
     
      //WebDriver driver = new ChromeDriver();
      //driver.get("https://www.google.com/");
     // loop();
     //LaunchBrowser arr = new LaunchBrowser();
     //arr.arrayList();
		sele();
	}
	public static void loop()
	{
		int i;                       
		
		for (i=0;i<5;i++)
		{
			System.out.println("started");
		}
	}
	public void arrayList()
	{
		ArrayList<String> a = new ArrayList<String>();
		
		a.add("Aarvik");
		System.out.println(a);
			
	}
	public static void sele()
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/client/");
		driver.manage().window().maximize();
		driver.findElement(By.linkText("Register")).click();
		driver.manage().window().maximize();
		
		
		WebElement dropdow = driver.findElement(By.xpath("//div/select[@formcontrolname='occupation']"));
		Select d = new Select(dropdow);
		d.selectByIndex(3);
		
		driver.findElement(By.xpath("//input[@type='email']")).sendKeys("saideep");
		
	}

}
