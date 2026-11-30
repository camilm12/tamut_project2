
package Project.tamut_project2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class SearchResultsPage {

    WebDriver driver;

    public SearchResultsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean computerScienceDisplayed() {
        return driver.findElement(By.xpath("//a[contains(@href, 'computer-science')]")).isDisplayed();
    }

    public void clickComputerScience() {
        driver.findElement(By.xpath("//a[contains(@href, 'computer-science')]")).click();
    }

    public boolean womenDisplayed() {
        return driver.findElement(By.linkText("Women for A&M Texarkana")).isDisplayed();
    }

    public void clickWomen() {
        driver.findElement(By.linkText("Women for A&M Texarkana")).click();
    }
}
