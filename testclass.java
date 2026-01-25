package pageFactory;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.testng.annotations.Test;

public class testclass {
	WebDriver driver;
  @BeforeClass
  public void setup() {
	  driver = new ChromeDriver();
	  driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	  driver.manage().window().fullscreen();
	  
	  
  }
  @Test(dataProvider="dp")
		 
  public void loginTest(String name , String psd) {
	  PageObject obj = new PageObject(driver);
	  
	  obj.username(name);
	  obj.password(psd);
	  obj.login();
	  
	  
  }
  
  @DataProvider(name="dp")
  public Object[][] data()
  {
	  return new Object[][] {
		  {
			  { "vaibhav"
			  "02Krishna@"}
		  }
	  
  }
	  
  }
  
}
