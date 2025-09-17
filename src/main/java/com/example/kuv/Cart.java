package com.example.kuv;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;


//тестирование добавления товаровв корзину
public class Cart {
    public static void main(String[] args) {
        System.setProperty("webdriver.chrome.driver","C:\\webdrivers\\chromedriver.exe");
        WebDriver driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.kuvalda.ru/");

        WebElement addToCardButton = driver.findElement(By.xpath("/html/body/div[12]/div/div/div[1]/div/div[7]/div"));
        addToCardButton.click();
        WebElement addToCardButton1 = driver.findElement(By.xpath("//*[@id=\"dialog_l\"]/div/div/div[2]/div/div/div[2]/a"));
        addToCardButton1.click();
//        WebElement removeButton = driver.findElement(By.xpath("/html/body/div[3]/div/div[2]/div[2]/div/div[1]/div[3]/div[2]/button"));
//        Assert.assertTrue(removeButton.isDisplayed());
//
//        WebElement cartBadge = driver.findElement(By.className("shopping_cart_badge"));
//        Assert.assertEquals(cartBadge.getText(),1);

    }
}

