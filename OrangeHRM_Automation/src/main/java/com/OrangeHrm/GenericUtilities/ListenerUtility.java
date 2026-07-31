package com.OrangeHrm.GenericUtilities;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.io.FileHandler;
import org.testng.ITestListener;
import org.testng.ITestResult;

public class ListenerUtility implements ITestListener {

	@Override
	public void onTestFailure(ITestResult result) {

		TakesScreenshot ts = (TakesScreenshot) Base_Test.sdriver;

		File temp = ts.getScreenshotAs(OutputType.FILE);

		File dset = new File(FrameWork_Constants.listenerScrnPath);

		try {
			FileHandler.copy(temp, dset);
		} catch (IOException e) {

			e.printStackTrace();
		}

	}

}
