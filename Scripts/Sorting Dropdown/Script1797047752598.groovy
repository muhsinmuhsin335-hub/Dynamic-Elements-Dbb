import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import org.openqa.selenium.WebElement

WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.waitForElementVisible(findTestObject('Object Repository/Login/Username'), 10)
WebUI.setText(findTestObject('Object Repository/Login/Username'), 'standard_user')
WebUI.setText(findTestObject('Object Repository/Login/Password'), 'secret_sauce')
WebUI.click(findTestObject('Object Repository/Login/Login Button'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Inventory/Products Sort'), 10)
WebUI.selectOptionByValue(findTestObject('Object Repository/Inventory/Products Sort'), 'lohi', false)

WebUI.waitForElementVisible(findTestObject('Object Repository/Inventory/First Product Name lohi'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/Inventory/First Product Name lohi'), 'Sauce Labs Onesie')

List<WebElement> priceElements = WebUI.findWebElements(findTestObject('Object Repository/Inventory/Product Price'), 10)
List<Double> actualPrices = priceElements.collect { it.getText().replace('$', '').toDouble() }
List<Double> expectedPrices = actualPrices.sort(false)

WebUI.verifyEqual(actualPrices.size(), 6)
WebUI.verifyMatch(actualPrices.toString(), expectedPrices.toString(), false)

WebUI.closeBrowser()