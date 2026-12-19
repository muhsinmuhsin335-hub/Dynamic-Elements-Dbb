import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI

WebUI.openBrowser('')
WebUI.navigateToUrl('https://www.saucedemo.com/')

WebUI.waitForElementVisible(findTestObject('Object Repository/Login/Username'), 10)
WebUI.setText(findTestObject('Object Repository/Login/Username'), 'standard_user')
WebUI.setText(findTestObject('Object Repository/Login/Password'), 'secret_sauce')
WebUI.click(findTestObject('Object Repository/Login/Login Button'))

WebUI.waitForElementVisible(findTestObject('Object Repository/Inventory/Products Title'), 10)
WebUI.verifyElementText(findTestObject('Object Repository/Inventory/Products Title'), 'Products')
WebUI.verifyElementPresent(findTestObject('Object Repository/Inventory/Product List'), 5)

WebUI.closeBrowser()