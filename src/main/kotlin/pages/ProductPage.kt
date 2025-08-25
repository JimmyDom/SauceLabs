package org.example.pages

import io.appium.java_client.MobileBy
import io.appium.java_client.android.AndroidDriver
import org.openqa.selenium.WebElement
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class ProductPage(private val driver: AndroidDriver) {
    private val wait = WebDriverWait(driver, Duration.ofSeconds(30))

    fun isProductsScreenDisplayed(): Boolean {
        return wait.until(
            ExpectedConditions.presenceOfElementLocated(
                MobileBy.AccessibilityId("test-PRODUCTS")
            )
        ).isDisplayed
    }

    fun isProductDisplayed(productName: String): Boolean {
        return try {
            findProductByName(productName).isDisplayed
        } catch (e: Exception) {
            false
        }
    }

    fun findProductByName(productName: String): WebElement {
        return wait.until(ExpectedConditions.presenceOfElementLocated(
            MobileBy.xpath("//android.widget.TextView[@text='$productName']")
        ))
    }

    fun getItemTitle(): WebElement? {
        return driver.findElement(MobileBy.AccessibilityId("test-Item title"))
    }

    fun addToCart(productName: String) {
        val addToCartBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
            MobileBy.xpath("//android.widget.TextView[@text='$productName']/following::android.widget.TextView[@text='ADD TO CART']")
        ))

        addToCartBtn.click()
    }

    fun addToCartWithScroll() {
        scrollToAddToCartButton()

        val addToCartBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
            MobileBy.xpath("//android.widget.TextView[@text='ADD TO CART']")
        ))

        addToCartBtn.click()
    }

    fun scrollToAddToCartButton() {
        driver.executeScript("mobile: scroll", mapOf(
            "strategy" to "accessibility id",
            "selector" to "test-ADD TO CART",
            "direction" to "down"
        ))
    }


}