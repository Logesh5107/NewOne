package com.OrangeHrm.GenericUtilities;

public interface FrameWork_Constants {

	Java_utility jutil = new Java_utility();

	static final String propertyfilepath = "./src/test/resources/testData/Config.properties";

	static final String reports = "./reports/" + jutil.LocalDateAndTime() + ".html";

	static final String Screenshotpath = "./Screenshots/" + jutil.LocalDateAndTime() + ".png";

	static final String listenerScrnPath = "./ListenerScreenshots/" + jutil.LocalDateAndTime() + ".png";

}
