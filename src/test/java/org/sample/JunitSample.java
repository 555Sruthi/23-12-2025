package org.sample;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertTrue;

import org.junit.Test;
import org.openqa.selenium.WebDriver;

public class JunitSample {

	public static WebDriver driver;

	@Test
	public void tc01() {

		String a = "Ha0no";

		char actual = a.charAt(2);

		boolean digit = Character.isDigit(actual);

		assertTrue(digit);

	}
}
