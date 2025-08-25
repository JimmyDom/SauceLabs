package tests

import io.appium.java_client.android.AndroidDriver
import org.example.pages.CartPage
import org.example.pages.LoginPage
import org.example.pages.ProductPage
import org.junit.jupiter.api.*
import org.openqa.selenium.remote.DesiredCapabilities
import java.net.URL

@TestInstance(TestInstance.Lifecycle.PER_CLASS)
class SauceLabsTest {
    private lateinit var driver: AndroidDriver
    private lateinit var loginPage: LoginPage
    private lateinit var productPage: ProductPage
    private lateinit var cartPage: CartPage

    @BeforeAll
    fun setUp() {
        val caps = DesiredCapabilities().apply {
            setCapability("platformName", "Android")
            setCapability("deviceName", "emulator-5554")
            setCapability("automationName", "UiAutomator2")
            setCapability(
                "app",
                "/Users/rualtg8/AquaProjects/SauceLabs/src/test/resources/SauceLabs.apk"
            )
            setCapability("appPackage", "com.swaglabsmobileapp")
            setCapability("appActivity", "com.swaglabsmobileapp.MainActivity")
            setCapability("appWaitActivity", "com.swaglabsmobileapp.MainActivity")
            setCapability("enforceXPath1", true)
            setCapability("appWaitDuration", 30000)
            setCapability("noReset", true)
        }

        driver = AndroidDriver(URL("http://127.0.0.1:4723"), caps)
        loginPage = LoginPage(driver)
        productPage = ProductPage(driver)
        cartPage = CartPage(driver)
    }

    @BeforeEach
    fun startApp() {
        driver.activateApp("com.swaglabsmobileapp")
    }

    @Test
    @DisplayName("Проверка успешного логина")
    fun loginTest() {
        loginPage.loginUser("standard_user", "secret_sauce")

        Assertions.assertTrue(
            productPage.isProductsScreenDisplayed(),
            "Экран продуктов не отображается"
        )
    }

    @Test
    @DisplayName("Проверка страницы товара")
    fun checkProductListTest() {
        loginPage.loginUser("standard_user", "secret_sauce")
        Assertions.assertTrue(productPage.isProductsScreenDisplayed(), "Экран товаров не открылся")

        productPage.getItemTitle()?.click()

        val productName = "Sauce Labs Backpack"
        Assertions.assertTrue(
            productPage.isProductDisplayed(productName),
            "Товар $productName не найден на экране"
        )
    }

    @Test
    @DisplayName("Покупка товара на странице продукта")
    fun buyProductListTest() {
        loginPage.loginUser("standard_user", "secret_sauce")
        Assertions.assertTrue(productPage.isProductsScreenDisplayed(), "Экран товаров не открылся")

        productPage.getItemTitle()?.click()
        val productName = "Sauce Labs Backpack"

        productPage.addToCartWithScroll()
        cartPage.openCart()

        Assertions.assertTrue(
            cartPage.isProductInCart(productName),
            "Товар $productName не найден в корзине"
        )
    }

    @Test
    @DisplayName("Покупка товара с главной страницы")
    fun buyProductMainListTest() {
        loginPage.loginUser("standard_user", "secret_sauce")
        Assertions.assertTrue(productPage.isProductsScreenDisplayed(), "Экран товаров не открылся")

        val productName = "Sauce Labs Bike Light"

        productPage.addToCart(productName)
        cartPage.openCart()

        Assertions.assertTrue(
            cartPage.isProductInCart(productName),
            "Товар $productName не найден в корзине"
        )

    }

    @AfterEach
    fun stopApp() {
        loginPage.stopApp()
    }

    @AfterAll
    fun tearDown() {
        loginPage.stopApp() //на случай если какой то тест упадет
        driver.quit()
    }
}
