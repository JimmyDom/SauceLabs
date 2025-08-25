package org.example.pages

import io.appium.java_client.android.AndroidDriver
import io.appium.java_client.MobileBy
import org.openqa.selenium.support.ui.ExpectedConditions
import org.openqa.selenium.support.ui.WebDriverWait
import java.time.Duration

class CartPage(private val driver: AndroidDriver) {

    private val wait = WebDriverWait(driver, Duration.ofSeconds(30))

    fun openCart(): CartPage {
        val cartIcon = driver.findElement(MobileBy.AccessibilityId("test-Cart"))
        cartIcon.click()
        return this
    }

    fun isProductInCart(productName: String): Boolean {
        return try {
            val productTitle = wait.until(ExpectedConditions.presenceOfElementLocated(
                MobileBy.xpath("//android.widget.TextView[@text='$productName']")
            ))
            productTitle.isDisplayed
        } catch (e: Exception) {
            false
        }
    }
}
