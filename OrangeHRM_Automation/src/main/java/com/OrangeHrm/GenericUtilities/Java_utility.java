package com.OrangeHrm.GenericUtilities;

import java.time.LocalDateTime;

public class Java_utility {
	
	
	public String LocalDateAndTime()
	{
			 String dateAndTime = LocalDateTime.now().toString().replace(":", "").replace("-", "").replaceAll(",","");
			 
			 return dateAndTime;
	}

}