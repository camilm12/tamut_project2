
package Project.tamut_project2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ComputerSciencePage {

    WebDriver driver;

    public ComputerSciencePage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean accreditation() {
        return driver.findElement(By.linkText("Accreditation")).isDisplayed();
    }

    public boolean faculty() {
        return driver.findElement(By.linkText("Faculty")).isDisplayed();
    }

    public boolean applyToday() {
        return driver.findElement(By.linkText("Apply to A&M Texarkana Today")).isDisplayed();
    }

    public boolean visitUsDisplayed() {
        return driver.findElement(By.linkText("Visit Us")).isDisplayed();
    }

    public void clickVisitUs() {
        driver.findElement(By.linkText("Visit Us")).click();
    }
}
