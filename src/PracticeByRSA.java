import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class PracticeByRSA {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         WebDriver driver = new ChromeDriver();
         driver.get("https://rahulshettyacademy.com/angularpractice/");
         driver.manage().window().maximize();
         driver.findElement(By.xpath("//div/input[@name='name']")).sendKeys("Snehal Sai Avhad");
         driver.findElement(By.xpath("//div/input[@name='email']")).sendKeys("snehalandhale86@gmail.com");
         driver.findElement(By.xpath("//div/input[@type='password']")).sendKeys("Test@123");
         System.out.println(driver.findElement(By.xpath("//div/input[@type='checkbox']")).isSelected());
         driver.findElement(By.xpath("//div/input[@type='checkbox']")).click();
         System.out.println(driver.findElement(By.xpath("//div/input[@type='checkbox']")).isSelected());
         WebElement dropd = driver.findElement(By.xpath("//select[@id='exampleFormControlSelect1']"));
         Select d = new Select(dropd);
         d.selectByIndex(1);
         driver.findElement(By.xpath("//div/input[@id='inlineRadio1']")).click();
         driver.findElement(By.xpath("//div/input[@name='bday']")).sendKeys("10221990");
         driver.findElement(By.className("btn")).click();
         System.out.println(driver.findElement(By.xpath("//div[@xpath='1']")).getText());
         
         
	}

}
