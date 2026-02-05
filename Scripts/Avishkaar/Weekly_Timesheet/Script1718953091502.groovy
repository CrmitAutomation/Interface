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

WebUI.callTestCase(findTestCase('Avishkaar/Login_Functionality'), [:], FailureHandling.STOP_ON_FAILURE)

WebUI.delay(4)

WebUI.click(findTestObject('Avishkaar Object Repository/Timesheet'))

WebUI.waitForElementVisible(findTestObject('Avishkaar Object Repository/Timesheet_New'), 0)

WebUI.delay(4)

WebUI.click(findTestObject('Avishkaar Object Repository/Timesheet_New'))

WebUI.delay(6)

WebUI.clearText(findTestObject('Avishkaar Object Repository/Timesheet_StartDate'))

WebUI.delay(3)

WebUI.sendKeys(findTestObject(null), 'May 6, 2024')

WebUI.delay(3)

WebUI.click(findTestObject('Avishkaar Object Repository/Ok_Button'))

WebUI.delay(3)

WebUI.click(findTestObject('Avishkaar Object Repository/Others_Object'))

WebUI.delay(3)

WebUI.click(findTestObject('Avishkaar Object Repository/Category'))

WebUI.delay(3)

WebUI.click(findTestObject('Avishkaar Object Repository/Category_Picklist'))

WebUI.delay(3)

WebUI.sendKeys(findTestObject('Avishkaar Object Repository/Hours'), '2')

WebUI.delay(3)

WebUI.sendKeys(findTestObject('Avishkaar Object Repository/Description'), 'Internal Meetings')

WebUI.delay(3)

WebUI.click(findTestObject('Avishkaar Object Repository/Clone'))

WebUI.delay(3)

WebUI.click(findTestObject('Avishkaar Object Repository/Ok'))

WebUI.delay(5)

WebUI.scrollToElement(findTestObject('Avishkaar Object Repository/Save_as_Draft'), 0)

WebUI.delay(3)

WebUI.click(findTestObject('Avishkaar Object Repository/Save_as_Draft'))

WebUI.delay(10)

WebUI.click(findTestObject('Avishkaar Object Repository/Timesheet_Link'))

WebUI.delay(5)

WebUI.click(findTestObject('Avishkaar Object Repository/Edit_Timesheet'))

WebUI.delay(10)

WebUI.click(findTestObject('Avishkaar Object Repository/Others_Object'))

WebUI.delay(3)

for (def index : (0..4)) 
	{
    WebUI.click(findTestObject('Avishkaar Object Repository/Delete_Button'))
    WebUI.click(findTestObject('Avishkaar Object Repository/Yes_Button'))
	}

WebUI.click(findTestObject('Avishkaar Object Repository/Save_as_Draft'))

WebUI.delay(6)

WebUI.click(findTestObject('Avishkaar Object Repository/AccountName_Click'))

WebUI.delay(3)

WebUI.click(findTestObject('Avishkaar Object Repository/LogOut'))

WebUI.waitForElementPresent(findTestObject('Avishkaar Object Repository/Username'), 0)

WebUI.delay(3)

WebUI.closeBrowser()

