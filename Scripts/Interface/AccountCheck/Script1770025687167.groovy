import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject
import static com.kms.katalon.core.testobject.ObjectRepository.findWindowsObject
import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.cucumber.keyword.CucumberBuiltinKeywords as CucumberKW
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testng.keyword.TestNGBuiltinKeywords as TestNGKW
import com.kms.katalon.core.testobject.TestObject as TestObject
import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.windows.keyword.WindowsBuiltinKeywords as Windows
import internal.GlobalVariable as GlobalVariable
import org.openqa.selenium.Keys as Keys
import com.kms.katalon.core.webui.common.WebUiCommonHelper as WebUiCommonHelper
import org.openqa.selenium.WebElement as WebElement

WebUI.click(findTestObject('InterfaceRepository/AppLauncher'))

WebUI.setText(findTestObject('InterfaceRepository/AppLauncherInput'), Appname)

/*
 * WebUI.waitForElementClickable(findTestObject('Interface
 * repository/AppLauncherInputClick'), 5)
 * 
 * WebUI.click(findTestObject('InterfaceRepository/AppLauncherInputClick'))
 */
/*
 * TestObject AppLauncherInputClick = findTestObject('Object
 * Repository/InterfaceRepository/AppLauncherInputClick')
 */
TestObject AppLauncherInputClick = findTestObject('InterfaceRepository/AppLauncherInputClick')

WebUI.waitForElementClickable(AppLauncherInputClick, 20)

WebUI.executeJavaScript('arguments[0].click();', Arrays.asList(WebUiCommonHelper.findWebElement(AppLauncherInputClick, 10)))

TestObject Globalsearch1 = findTestObject('InterfaceRepository/Globalsearch')

WebUI.waitForElementClickable(Globalsearch1, 10)

WebUI.click(findTestObject('InterfaceRepository/Globalsearch'))

WebUI.setText(findTestObject('InterfaceRepository/GlobalSearch'), Globalsearch)

/* WebUI.click(findTestObject('InterfaceRepository/AccountClick')) */
WebUI.waitForElementClickable(globalSearch, 10)

WebUI.click(globalSearch)

WebUI.delay(5)

WebUI.sendKeys(globalSearch, Globalsearch)

WebUI.sendKeys(globalSearch, Keys.ENTER)

