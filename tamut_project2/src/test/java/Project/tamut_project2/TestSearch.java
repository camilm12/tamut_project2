package Project.tamut_project2;

import org.testng.annotations.Test;

import static org.testng.Assert.assertTrue;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestSearch {

	@Test
	public void testVisitUs() {
		System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://tamut.edu");
		
		Actions actions = new Actions(driver);
		actions.moveToElement(driver.findElement(By.linkText("About"))).perform();
		driver.findElement(By.linkText("Visit Us")).click();
		
		assertTrue(driver.findElement(By.linkText("Upcoming Events")).isDisplayed());
		
		assertTrue(driver.findElement(By.linkText("Schedule a Campus Tour")).isDisplayed());
		
		assertTrue(driver.findElement(By.linkText("Virtual Tour")).isDisplayed());
		
		assertTrue(driver.getTitle().contains("Visit Us"));
		
		driver.close();
		driver.quit();
	}
	
	@Test
	public void testSearchCS() {
	    System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://tamut.edu");

	    WebElement searchBox = driver.findElement(By.id("searchBox"));
	    searchBox.sendKeys("Computer Science" + Keys.ENTER);

	    WebElement csHyberLink = driver.findElement(By.xpath("//a[contains(@href, 'computer-science')]"));

	    assertTrue(csHyberLink.isDisplayed());

	    csHyberLink.click();

	    assertTrue(driver.findElement(By.linkText("Accreditation")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Faculty")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Apply to A&M Texarkana Today")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Visit Us")).isDisplayed());

	    driver.findElement(By.linkText("Visit Us")).click();

	    assertTrue(driver.findElement(By.linkText("Upcoming Events")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Schedule a Campus Tour")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Virtual Tour")).isDisplayed());

	    assertTrue(driver.getTitle().contains("Visit Us"));

	    driver.close();
	    driver.quit();
	}
	
	@Test
	public void testComputerScienceDepartment() {
	    System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://tamut.edu");

	    driver.findElement(By.linkText("Academics")).click();

	    assertTrue(driver.findElement(By.linkText("Undergraduate Programs")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Graduate Programs")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Doctorate Program")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Online Programs")).isDisplayed());

	    WebElement csHyperLink = driver.findElement(By.xpath("//a[contains(@href, 'computer-science') and contains(., 'Learn More')]"));

	    Actions actions = new Actions(driver);
	    actions.moveToElement(csHyperLink).perform();
	    csHyperLink.click();

	    assertTrue(driver.findElement(By.linkText("Accreditation")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Faculty")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Apply to A&M Texarkana Today")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Visit Us")).isDisplayed());

	    driver.findElement(By.linkText("Visit Us")).click();

	    assertTrue(driver.findElement(By.linkText("Upcoming Events")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Schedule a Campus Tour")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Virtual Tour")).isDisplayed());

	    assertTrue(driver.getTitle().contains("Visit Us"));

	    driver.close();
	    driver.quit();
	}
	
	@Test
	public void testSearchWomen() {
	    System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://tamut.edu");

	    WebElement searchBox = driver.findElement(By.id("searchBox"));
	    searchBox.sendKeys("Women" + Keys.ENTER);

	    WebElement womenHyperLink = driver.findElement(By.linkText("Women for A&M Texarkana"));

	    assertTrue(womenHyperLink.isDisplayed());

	    womenHyperLink.click();

	    assertTrue(driver.findElement(By.linkText("Make a Scholarship Donation")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Join Women for A&M Texarkana")).isDisplayed());

	    assertTrue(driver.getTitle().contains("Women for A&M Texarkana"));

	    driver.close();
	    driver.quit();
	}
	
	@Test
	public void testAlumniWomen() {
	    System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

	    WebDriver driver = new ChromeDriver();
	    driver.manage().window().maximize();
	    driver.get("https://tamut.edu");

	    driver.findElement(By.linkText("Alumni & Friends")).click();

	    assertTrue(driver.findElement(By.linkText("Order Alumni Brick")).isDisplayed());

	    //assertTrue(driver.findElement(By.linkText("Join the Alumni Association")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Update Alumni Information")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Women for A&M-Texarkana")).isDisplayed());

	    driver.findElement(By.linkText("Women for A&M-Texarkana")).click();

	    assertTrue(driver.findElement(By.linkText("Make a Scholarship Donation")).isDisplayed());

	    assertTrue(driver.findElement(By.linkText("Join Women for A&M Texarkana")).isDisplayed());

	    assertTrue(driver.getTitle().contains("Women for A&M Texarkana"));

	    driver.close();
	    driver.quit();
	}
}