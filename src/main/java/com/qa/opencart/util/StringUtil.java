package com.qa.opencart.util;

public class StringUtil {

	public static String getRandomEmailid() {
		String emaiId = "testAutomation" + System.currentTimeMillis() + "@opencart.com";

		return emaiId;
	}

}
