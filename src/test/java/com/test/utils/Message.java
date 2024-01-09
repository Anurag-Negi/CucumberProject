package com.test.utils;

import org.testng.Reporter;

public class Message {

	protected static final String fail = "[ASSERT FAIL]: ";
	protected static final String info = "[INFO]: ";
	protected static final String pass = "[ASSERT PASS]: ";
	protected static final String action = "[ACTION]: ";

	public static String log(String message) {
		return reportMessage(info, message);
	}

	public static String pass(String message) {
		return reportMessage(pass, message);
	}

	public static String fail(String message) {
		return reportMessage(fail, message);
	}

	public static String action(String message) {
		return reportMessage(action, message);
	}

	public static String reportMessage(String prefix, String message) {
		Reporter.log(prefix + message, true);
		return prefix + message;
	}
}
