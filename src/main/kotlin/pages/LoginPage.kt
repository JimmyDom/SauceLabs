package org.example.pages

import io.appium.java_client.MobileBy
import io.appium.java_client.android.AndroidDriver

class LoginPage(private val driver: AndroidDriver) {
    fun enterUsername(username: String) {
        driver.findElement(MobileBy.AccessibilityId("test-Username")).sendKeys(username)
    }

    fun enterPassword(password: String) {
        driver.findElement(MobileBy.AccessibilityId("test-Password")).sendKeys(password)
    }

    fun clickLogin() {
        driver.findElement(MobileBy.AccessibilityId("test-LOGIN")).click()
    }

    fun loginUser(username: String, password: String) {
        enterUsername("standard_user")
        enterPassword("secret_sauce")
        clickLogin()
    }

    fun stopApp() {
        val process = ProcessBuilder().command("adb", "shell", "am", "force-stop", "com.swaglabsmobileapp").start()
        process.waitFor()
        println("Приложение com.swaglabsmobileapp остановлено")
    }
}