package org.sample;

public class TestOneSmple extends BaseClass {

	public static void main(String[] args) {

		BrowserLaunch("edge");
		loadUrl("https://www.amazom.in/");
		maximize();
		setSize(300, 300);
		setPosition(400, 400);
	}
}
