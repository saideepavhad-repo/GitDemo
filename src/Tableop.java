import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Tableop {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("window.scrollBy(0,600)","");
		Thread.sleep(3000);
		int tr = driver.findElements(By.xpath("//div[@class='left-align']/fieldset/table[@id='product']/tbody/tr")).size();
		System.out.println(tr); //Total Number of row
		int th = driver.findElements(By.xpath("//div[@class='left-align']/fieldset/table[@id='product']/tbody/tr/th")).size();
		System.out.println(th); //total number of column
		String row = driver.findElement(By.xpath("//div[@class='left-align']/fieldset/table[@id='product']/tbody/tr[position()=3]")).getText();
		System.out.println(row); //Print row number 2 
		List<WebElement> col = driver.findElements(By.xpath("//div[@class='left-align']/fieldset/table[@id='product']/tbody/tr/td[position()=3]"));
		
		int sum=0;
		for(int i=0;i<col.size();i++) {
			String s = col.get(i).getText();
			int j =Integer.parseInt(s);
			sum = sum+j;
			
		}
		System.out.println(sum); // Print sum of 3rd column
		System.out.println("sum");
		

	}

}
