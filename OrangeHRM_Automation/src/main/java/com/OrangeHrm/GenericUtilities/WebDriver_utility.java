package com.OrangeHrm.GenericUtilities;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebDriver_utility {

	public void WebpagetakeScreenshots(WebDriver driver) throws IOException {
		TakesScreenshot ts = (TakesScreenshot) driver;

		File temp = ts.getScreenshotAs(OutputType.FILE);

		File dest = new File(FrameWork_Constants.Screenshotpath);

		FileHandler.copy(temp, dest);
	}

	public void javaScriptExecutorclick(WebDriver driver, WebElement ele) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arguments[0].click;", ele);

	}

	public void javaScriptScrollIntoView(WebDriver driver, WebElement ele) {

		JavascriptExecutor js = (JavascriptExecutor) driver;

		js.executeScript("arugument[0].scrollIntoView(true);", ele);
	}

	public void explicitWait(WebDriver driver, WebElement ele) {

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));

		wait.until(ExpectedConditions.visibilityOf(ele));
	}

	public void mouse_Action(WebDriver driver, WebElement ele) {
		Actions act = new Actions(driver);

		act.moveToElement(ele).click().perform();
		;

	}

	public void Dropdwon_Select(WebElement ele, String text) {
		Select sel = new Select(ele);
//		sel.selectByIndex(index);

		sel.selectByVisibleText(text);
	}

	public void robot() throws AWTException {
		Robot s = new Robot();

		s.keyPress(KeyEvent.VK_DOWN);
		s.keyRelease(KeyEvent.VK_DOWN);
		s.keyPress(KeyEvent.VK_ENTER);
		s.keyPress(KeyEvent.VK_ENTER);

	}

}
