import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.model.FailureHandling
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.webui.driver.DriverFactory
import org.openqa.selenium.By

WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.waitForElementVisible(findTestObject('Object Repository/Login/Username'), 10)
WebUI.setText(findTestObject('Object Repository/Login/Username'), 'standard_user')
WebUI.setText(findTestObject('Object Repository/Login/Password'), 'secret_sauce')
WebUI.click(findTestObject('Object Repository/Login/Login Button'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Inventory/Products Title'), 10)

if (!DriverFactory.getWebDriver().findElements(By.id('remove-sauce-labs-backpack')).isEmpty()) {
    WebUI.click(findTestObject('Object Repository/Inventory/Remove Backpack'))
    WebUI.waitForElementVisible(findTestObject('Object Repository/Inventory/Add Backpack'), 10)
}

WebUI.waitForElementClickable(findTestObject('Object Repository/Inventory/Add Backpack'), 10)
WebUI.click(findTestObject('Object Repository/Inventory/Add Backpack'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Cart/Cart Link'), 10)
WebUI.click(findTestObject('Object Repository/Cart/Cart Link'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Cart/Cart Item Name'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/Cart/Cart Item Name'), 'Sauce Labs Backpack')

WebUI.waitForElementClickable(findTestObject('Object Repository/Cart/Checkout Button'), 10)
WebUI.click(findTestObject('Object Repository/Cart/Checkout Button'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout/First Name'), 10)
WebUI.setText(findTestObject('Object Repository/Checkout/First Name'), 'Airi')
WebUI.setText(findTestObject('Object Repository/Checkout/Last Name'), 'Miho')
WebUI.setText(findTestObject('Object Repository/Checkout/Postal Code'), '7777')
WebUI.click(findTestObject('Object Repository/Checkout/Continue Button'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout/Overview'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/Checkout/Overview'), 'Checkout: Overview')
WebUI.verifyElementText(findTestObject('Object Repository/Cart/Cart Item Name'), 'Sauce Labs Backpack')

WebUI.waitForElementClickable(findTestObject('Object Repository/Checkout/Finish Button'), 10)
WebUI.click(findTestObject('Object Repository/Checkout/Finish Button'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Checkout/Complete Title'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/Checkout/Complete Title'), 'Checkout: Complete!')
WebUI.verifyElementText(findTestObject('Object Repository/Checkout/Complete Header'), 'Thank you for your order!')

WebUI.closeBrowser()

