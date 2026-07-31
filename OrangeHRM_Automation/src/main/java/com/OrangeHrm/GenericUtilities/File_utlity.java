package com.OrangeHrm.GenericUtilities;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

public class File_utlity {

	public String readDataFromProperties(String key) throws FileNotFoundException {
		FileInputStream fis = new FileInputStream(FrameWork_Constants.propertyfilepath);

		Properties pro = new Properties();

		try {
			pro.load(fis);
		} catch (IOException e) {

			e.printStackTrace();
		}

		String val = pro.getProperty(key);

		return val;

	}

}
