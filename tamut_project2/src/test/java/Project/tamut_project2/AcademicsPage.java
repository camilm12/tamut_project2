
package Project.tamut_project2;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class AcademicsPage {

    WebDriver driver;

    public AcademicsPage(WebDriver driver) {
        this.driver = driver;
    }

    public boolean undergraduatePrograms() {
        return driver.findElement(By.linkText("Undergraduate Programs")).isDisplayed();
    }

    public boolean graduatePrograms() {
        return driver.findElement(By.linkText("Graduate Programs")).isDisplayed();
    }

    public boolean doctorateProgram() {
        return driver.findElement(By.linkText("Doctorate Program")).isDisplayed();
    }

    public boolean onlinePrograms() {
        return driver.findElement(By.linkText("Online Programs")).isDisplayed();
    }
    
    public void clickComputerScience() {
        WebElement csHyperLink = driver.findElement(By.xpath("//a[contains(@href, 'computer-science') and contains(., 'Learn More')]"));

        Actions actions = new Actions(driver);
        actions.moveToElement(csHyperLink).perform();
        csHyperLink.click();
    }
    	
   }

