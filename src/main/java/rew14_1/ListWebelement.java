package rew14_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class ListWebelement {
    public static void main(String[] args) {

        WebDriver driver = new ChromeDriver();
        driver.manage().timeouts().implicitlyWait(Duration.ofMillis(500));
        driver.get("https://www.selenium.dev/selenium/web/web-form.html");
        List<String> text = new ArrayList<>();
        List<WebElement> elements = driver.findElements(By.tagName("td"));

        for (WebElement element : elements) {
            text.add(element.getText());
        }
        System.out.println(text);
        driver.quit();

//
//        private static void sots () {
//
//        }
//        private static void Lists () {

    }
}
