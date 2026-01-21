package TestCase;

import org.testng.annotations.Test;
import org.testng.AssertJUnit;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Demo2 {
	
	@Test
		public void samp() {
			WebDriver driver = new ChromeDriver();
			driver.manage().window().maximize();
			driver.get("https://www.rediff.com/");
			WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
			wait.until(ExpectedConditions.titleIs("Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus"));
			AssertJUnit.assertEquals(driver.getTitle(),"Rediff.com: News | Rediffmail | Stock Quotes | Rediff Gurus");
		}
		
	}


