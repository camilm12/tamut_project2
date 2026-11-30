
package Project.tamut_project2;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;

public class HomePage {

    WebDriver driver;

    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    public void visitUs() {
        Actions actions = new Actions(driver);
        actions.moveToElement(driver.findElement(By.linkText("About"))).perform();
        driver.findElement(By.linkText("Visit Us")).click();
    }

    public void search(String text) {
        driver.findElement(By.id("searchBox")).sendKeys(text + Keys.ENTER);
    }

    public void clickAcademics() {
        driver.findElement(By.linkText("Academics")).click();
    }

    public void clickAlumni() {
        driver.findElement(By.linkText("Alumni & Friends")).click();
    }
}
