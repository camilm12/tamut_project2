
package Project.tamut_project2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class WomenPage {

    WebDriver driver;

    public WomenPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean scholarshipDonation() {
        return driver.findElement(By.linkText("Make a Scholarship Donation")).isDisplayed();
    }

    public boolean joinWomen() {
        return driver.findElement(By.linkText("Join Women for A&M Texarkana")).isDisplayed();
    }

    public String getTitle() {
        return driver.getTitle();
    }
}
