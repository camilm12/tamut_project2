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

    HomePage homePage = new HomePage(driver);
    homePage.visitUs();

    VisitUsPage visitUsPage = new VisitUsPage(driver);

    assertTrue(visitUsPage.upcomingEvents());
    assertTrue(visitUsPage.campusTour());
    assertTrue(visitUsPage.virtualTour());
    assertTrue(visitUsPage.getTitle().contains("Visit Us"));

    driver.close();
    driver.quit();
}

	

@Test
public void testSearchCS() {
    System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://tamut.edu");

    HomePage homePage = new HomePage(driver);
    homePage.search("Computer Science");

    SearchResultsPage searchPage = new SearchResultsPage(driver);

    assertTrue(searchPage.computerScienceDisplayed());
    searchPage.clickComputerScience();

    ComputerSciencePage csPage = new ComputerSciencePage(driver);

    assertTrue(csPage.accreditation());
    assertTrue(csPage.faculty());
    assertTrue(csPage.applyToday());
    assertTrue(csPage.visitUsDisplayed());

    csPage.clickVisitUs();

    VisitUsPage visitUsPage = new VisitUsPage(driver);

    assertTrue(visitUsPage.upcomingEvents());
    assertTrue(visitUsPage.campusTour());
    assertTrue(visitUsPage.virtualTour());
    assertTrue(visitUsPage.getTitle().contains("Visit Us"));

    driver.close();
    driver.quit();
}

	
@Test
public void testComputerScienceDepartment() {
    System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://tamut.edu");

    HomePage homePage = new HomePage(driver);
    homePage.clickAcademics();

    AcademicsPage academicsPage = new AcademicsPage(driver);

    assertTrue(academicsPage.undergraduatePrograms());
    assertTrue(academicsPage.graduatePrograms());
    assertTrue(academicsPage.doctorateProgram());
    assertTrue(academicsPage.onlinePrograms());

    academicsPage.clickComputerScience();

    ComputerSciencePage csPage = new ComputerSciencePage(driver);

    assertTrue(csPage.accreditation());
    assertTrue(csPage.faculty());
    assertTrue(csPage.applyToday());
    assertTrue(csPage.visitUsDisplayed());

    csPage.clickVisitUs();

    VisitUsPage visitUsPage = new VisitUsPage(driver);

    assertTrue(visitUsPage.upcomingEvents());
    assertTrue(visitUsPage.campusTour());
    assertTrue(visitUsPage.virtualTour());
    assertTrue(visitUsPage.getTitle().contains("Visit Us"));

    driver.close();
    driver.quit();
}
	
@Test
public void testSearchWomen() {
    System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://tamut.edu");

    HomePage homePage = new HomePage(driver);
    homePage.search("Women");

    SearchResultsPage searchPage = new SearchResultsPage(driver);

    assertTrue(searchPage.womenDisplayed());
    searchPage.clickWomen();

    WomenPage womenPage = new WomenPage(driver);

    assertTrue(womenPage.scholarshipDonation());
    assertTrue(womenPage.joinWomen());
    assertTrue(womenPage.getTitle().contains("Women for A&M Texarkana"));

    driver.close();
    driver.quit();
}
	
@Test
public void testAlumniWomen() {
    System.setProperty("webdriver.chrome.driver", "drivers/chromedriver.exe");

    WebDriver driver = new ChromeDriver();
    driver.manage().window().maximize();
    driver.get("https://tamut.edu");

    HomePage homePage = new HomePage(driver);
    homePage.clickAlumni();

    AlumniPage alumniPage = new AlumniPage(driver);

    assertTrue(alumniPage.orderAlumniBrick());
    assertTrue(alumniPage.updateAlumniInformation());
    assertTrue(alumniPage.womenDisplayed());

    alumniPage.clickWomen();

    WomenPage womenPage = new WomenPage(driver);

    assertTrue(womenPage.scholarshipDonation());
    assertTrue(womenPage.joinWomen());
    assertTrue(womenPage.getTitle().contains("Women for A&M Texarkana"));

    driver.close();
    driver.quit();
}
}