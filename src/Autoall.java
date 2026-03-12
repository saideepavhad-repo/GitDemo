import java.time.Duration;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class Autoall {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
	
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/"); //Hit the URL in chrome browser
		driver.manage().window().maximize();  //Maximize window
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5)); //Implicit wait of 5 Seconds
		
		driver.findElement(By.cssSelector("input.radioButton[value='radio2']")).click(); //Click on radio button using css selector
		
		WebElement val = driver.findElement(By.xpath("//div/fieldset/select[@id='dropdown-class-example']"));
		Select drp = new Select(val);
		drp.selectByIndex(2);
		
		driver.findElement(By.cssSelector("input#checkBoxOption1")).click();
		driver.findElement(By.cssSelector("input#checkBoxOption3")).click();
		driver.findElement(By.cssSelector("input#autocomplete")).sendKeys("Ind");
		Thread.sleep(9110);
		List<WebElement> Dy = driver.findElements(By.cssSelector("ul#ui-id-1 li div"));
		
		for(int i=0; i<Dy.size();i++) {

			if(Dy.get(i).getText().equals("India"))
			{
				Dy.get(i).click();
				break;	
			}
		}
		driver.findElement(By.cssSelector("button#openwindow")).click();
		
		Set<String> s  = driver.getWindowHandles();
		Iterator<String> it = s.iterator();
		String parent = it.next();
		String child = it.next();
		driver.switchTo().window(child);
		driver.close();
		driver.switchTo().window(parent);
		String t = driver.getTitle();
		System.out.println(t);
		
		driver.findElement(By.cssSelector("a#opentab")).click();
		Thread.sleep(5000);
		Set<String> d  = driver.getWindowHandles();
		Iterator<String> iti = d.iterator();
		String parent1 = iti.next();
		String child1 = iti.next();
		driver.switchTo().window(child1);
		driver.close();
		driver.switchTo().window(parent1);
		
		driver.findElement(By.cssSelector("input#name")).sendKeys("Saideep");
		Thread.sleep(5000);
		driver.findElement(By.cssSelector("input#alertbtn")).click();
		Thread.sleep(5000);
		driver.switchTo().alert().accept();
		driver.findElement(By.cssSelector("input#confirmbtn")).click();
		Thread.sleep(5000);
		driver.switchTo().alert().dismiss();
		JavascriptExecutor js = (JavascriptExecutor) driver;
	    js.executeScript("window.scrollBy(0,950)", "");
		Actions a = new Actions(driver);
		WebElement m = driver.findElement(By.cssSelector("button#mousehover"));
		a.moveToElement(m).build().perform();
		Thread.sleep(3000);
		 js.executeScript("window.scrollBy(0,1100)", "");
		driver.switchTo().frame(driver.findElement(By.cssSelector("iframe#courses-iframe")));
		driver.findElement(By.linkText("Practice")).click();
		driver.switchTo().window(parent);
		System.out.println(driver.getTitle());
		
		
	}	
}