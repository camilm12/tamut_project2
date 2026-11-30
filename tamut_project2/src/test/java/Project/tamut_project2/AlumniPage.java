
package Project.tamut_project2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AlumniPage {

    WebDriver driver;

    public AlumniPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean orderAlumniBrick() {
        return driver.findElement(By.linkText("Order Alumni Brick")).isDisplayed();
    }

    public boolean updateAlumniInformation() {
        return driver.findElement(By.linkText("Update Alumni Information")).isDisplayed();
    }

    public boolean womenDisplayed() {
        return driver.findElement(By.linkText("Women for A&M-Texarkana")).isDisplayed();
    }

    public void clickWomen() {
        driver.findElement(By.linkText("Women for A&M-Texarkana")).click();
    }
}
