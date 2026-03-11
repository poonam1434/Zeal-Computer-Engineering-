import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class LoginTest {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.get("https://housing.com/in/buy/pune/pune");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10,TimeUnit.SECONDS);
		WebElement clickonprofile=driver.findElement(By.xpath("//img[@src=\"//c.housingcdn.com/demand/s/client/common/assets/tenant-avatar.cedc2f44.png\"]"));
		clickonprofile.click();
	
		WebElement Loginclick=driver.findElement(By.xpath("//button[text()=\"Login\"]"));
		Loginclick.click();
	   
	    WebElement mobno=driver.findElement(By.xpath("//input[@type=\"tel\"]"));
	    mobno.sendKeys("9373945024");
	    
	    WebElement Continue=driver.findElement(By.xpath("//button[text()=\"Continue\"]"));
	    Continue.click();
		
	    WebElement SaleType=driver.findElement(By.xpath("//button[text()=\"Continue\"]"));
	   Select s= new Select(SaleType);
	   s.selectByVisibleText("New Bookings");
	   
	   
		
		
	    
		
	}
	

}
