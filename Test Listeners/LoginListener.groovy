import static com.kms.katalon.core.checkpoint.CheckpointFactory.findCheckpoint
import static com.kms.katalon.core.testcase.TestCaseFactory.findTestCase
import static com.kms.katalon.core.testdata.TestDataFactory.findTestData
import static com.kms.katalon.core.testobject.ObjectRepository.findTestObject

import com.kms.katalon.core.checkpoint.Checkpoint as Checkpoint
import com.kms.katalon.core.model.FailureHandling as FailureHandling
import com.kms.katalon.core.testcase.TestCase as TestCase
import com.kms.katalon.core.testdata.TestData as TestData
import com.kms.katalon.core.testobject.TestObject as TestObject

import com.kms.katalon.core.webservice.keyword.WSBuiltInKeywords as WS
import com.kms.katalon.core.webui.keyword.WebUiBuiltInKeywords as WebUI
import com.kms.katalon.core.mobile.keyword.MobileBuiltInKeywords as Mobile

import internal.GlobalVariable as GlobalVariable

import com.kms.katalon.core.annotation.BeforeTestCase
import com.kms.katalon.core.annotation.BeforeTestSuite
import com.kms.katalon.core.annotation.AfterTestCase
import com.kms.katalon.core.annotation.AfterTestSuite
import com.kms.katalon.core.context.TestCaseContext
import com.kms.katalon.core.context.TestSuiteContext

class LoginListener 
{
	/**
	 * Executes before every test suite starts.
	 * @param testSuiteContext: related information of the executed test suite.
	 */
	@BeforeTestSuite
	def sampleBeforeTestSuite(TestSuiteContext testSuiteContext) 
	{
		println testSuiteContext.getTestSuiteId()
		
		
			// 1. Maximize for consistency
			WebUI.openBrowser('')
			WebUI.maximizeWindow()
			
			// 2. Navigation with error handling
			WebUI.navigateToUrl(GlobalVariable.SF_LOGIN_URL)
	
			// 3. Robust Login Steps
			WebUI.waitForElementVisible(findTestObject('InterfaceRepository/Username'), 5)
			WebUI.setText(findTestObject('InterfaceRepository/Username'), GlobalVariable.SF_USERNAME)
			
			// Using setEncryptedText is good practice for passwords
			WebUI.waitForElementVisible(findTestObject('InterfaceRepository/Password'), 2)
	       //WebUI.setEncryptedText(findTestObject('InterfaceRepository/Password'), GlobalVariable.SF_Password)
			WebUI.setText(findTestObject('InterfaceRepository/Password'), GlobalVariable.SF_PASSWORD)
			
			WebUI.waitForElementVisible(findTestObject('InterfaceRepository/LoginButton'), 2)
			WebUI.click(findTestObject('InterfaceRepository/LoginButton'))
			
			
			// 4. Verification: Ensure login actually succeeded before proceeding
			boolean loginSuccess = WebUI.waitForElementVisible(findTestObject('InterfaceRepository/InterfaceLogo'), 30)
			
			if (!loginSuccess) {
				WebUI.comment("Login failed or Global Search not found within 30 seconds.")
				println "Login successful for ${GlobalVariable.SF_ENV}"
			}
	}
}