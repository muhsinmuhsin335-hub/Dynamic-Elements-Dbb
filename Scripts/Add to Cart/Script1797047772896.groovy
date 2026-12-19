import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement

WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.waitForElementVisible(findTestObject('Object Repository/Login/Username'), 10)
WebUI.setText(findTestObject('Object Repository/Login/Username'), 'standard_user')
WebUI.setText(findTestObject('Object Repository/Login/Password'), 'secret_sauce')
WebUI.click(findTestObject('Object Repository/Login/Login Button'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Inventory/Backpack Price'), 10)
String expectedName = 'Sauce Labs Backpack'
String expectedPrice = WebUI.getText(findTestObject('Object Repository/Inventory/Backpack Price'))

WebUI.waitForElementClickable(findTestObject('Object Repository/Inventory/Add Backpack'), 10)
WebUI.click(findTestObject('Object Repository/Inventory/Add Backpack'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Inventory/Remove Backpack'), 10)
WebUI.verifyElementVisible(findTestObject('Object Repository/Inventory/Remove Backpack'))
WebUI.verifyElementText(findTestObject('Object Repository/Cart/Cart Badge'), '1')

WebUI.click(findTestObject('Object Repository/Cart/Cart Link'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Cart/Cart Title'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/Cart/Cart Title'), 'Your Cart')

List<WebElement> cartItems = WebUI.findWebElements(findTestObject('Object Repository/Cart/Cart Item List'), 10)
WebUI.verifyEqual(cartItems.size(), 1)

WebUI.verifyElementText(findTestObject('Object Repository/Cart/Cart Item Name'), expectedName)
WebUI.verifyElementText(findTestObject('Object Repository/Cart/Cart Item Price'), expectedPrice)
WebUI.verifyElementText(findTestObject('Object Repository/Cart/Cart Item Quantity'), '1')
WebUI.click(findTestObject('Object Repository/Cart/Cart Link'))

WebUI.closeBrowser()
