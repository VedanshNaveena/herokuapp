package options;

import java.time.Duration;
import java.util.Collections;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import io.github.bonigarcia.wdm.WebDriverManager;

public class dropdown {
	
	@Test
	public void verifyDisabledPlaceholderCannotBeSelected() {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");
		options.addArguments("--no-sandbox");
		options.addArguments("--disable-dev-shm-usage");
		options.addArguments("--incognito");
		options.addArguments("--window-size=1920,1080");

		options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().timeouts()
        .pageLoadTimeout(Duration.ofSeconds(60));
		
		
		
		driver.get("https://the-internet.heroapp.com/");
		String ExpectedUrl = "https://the-internet.herokuapp.com/";
		Assert.assertEquals(driver.getCurrentUrl(), ExpectedUrl, "home page url is not directed properly");
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		String dropdownText = "dropdown";
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//input[@id='example-filter']"))).sendKeys(dropdownText);
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[normalize-space()='Dropdown']"))).click();
		String dropdownExpectedUrl = "https://the-internet.herokuapp.com/dropdown";
		Assert.assertEquals(driver.getCurrentUrl(), dropdownExpectedUrl, "dropdownUrl is not listed correclty");
		WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//select[@id='dropdown']")));
		
		Select select = new Select(dropdown);
		
		WebElement placeholder = wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath("//option[@disabled='disabled']")));
		
		Assert.assertFalse(placeholder.isEnabled(), "palceholder is enabled, it should be disabled");
		Assert.assertTrue(placeholder.isSelected(), "it is not selected, it should be selected");
		
		
	}
	
	@Test
	public void openABPage() {
		
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--headless=new");
		options.addArguments("--no-sandbox");
		options.addArguments("--disable-dev-shm-usage");
		options.addArguments("--incognito");
		options.addArguments("--window-size=1920,1080");

		options.setExperimentalOption("excludeSwitches", Collections.singletonList("enable-automation"));

		WebDriverManager.chromedriver().setup();

		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().timeouts()
        .pageLoadTimeout(Duration.ofSeconds(60));

		driver.get("https://the-internet.herokuapp.com/abtest");
		
          		
		
	}
	
	public void addCustomer() {
		
		
	}
	
	public void createVendors() {
		
		
	}
	
	
	

}
