
package Project.tamut_project2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class VisitUsPage {

    WebDriver driver;

    public VisitUsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean upcomingEvents() {
        return driver.findElement(By.linkText("Upcoming Events")).isDisplayed();
    }

    public boolean campusTour() {
        return driver.findElement(By.linkText("Schedule a Campus Tour")).isDisplayed();
    }

    public boolean virtualTour() {
        return driver.findElement(By.linkText("Virtual Tour")).isDisplayed();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
