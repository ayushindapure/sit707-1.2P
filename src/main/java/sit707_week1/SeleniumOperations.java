package sit707_week1;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class SeleniumOperations {

	public static void open_chrome_and_close() {
		System.out.println("Hello from 224880003, Ayush Indapure");
		System.setProperty("webdriver.chrome.driver", "/Users/ayushindapure/selenium/chromedriver");

		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);

		sleep(2);

		// Close browser
		// driver.close();
	}

	public static void open_chrome_maximize_close() {
		System.out.println("Hello from 224880003, Ayush Indapure");
		System.setProperty("webdriver.chrome.driver", "/Users/ayushindapure/selenium/chromedriver");

		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);

		sleep(2);

		// Maximize window
		driver.manage().window().maximize();
		sleep(2);

		// Close browser
		// driver.close();
	}

	public static void load_web_page_close() {
		System.out.println("Hello from 224880003, Ayush Indapure");
		System.setProperty("webdriver.chrome.driver", "/Users/ayushindapure/selenium/chromedriver");

		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);

		sleep(2);

		// Load Google
		driver.get("https://www.google.com");
		sleep(2);

		// Close browser
		// driver.close();
	}

	public static void open_chrome_loadpage_resize_close() {
		System.out.println("Hello from 224880003, Ayush Indapure");
		System.setProperty("webdriver.chrome.driver", "/Users/ayushindapure/selenium/chromedriver");

		System.out.println("Fire up chrome browser.");
		WebDriver driver = new ChromeDriver();
		System.out.println("Driver info: " + driver);

		sleep(2);

		// Load Google
		driver.get("https://www.google.com");

		// Resize to 640x480
		driver.manage().window().setSize(new Dimension(640, 480));
		sleep(2);

		// Resize to 1280x960
		driver.manage().window().setSize(new Dimension(1280, 960));
		sleep(2);

		// Close browser
		// driver.close();
	}

	private static void sleep(int seconds) {
		try {
			Thread.sleep(seconds * 1000);
		} catch (InterruptedException e) {
			e.printStackTrace();
		}
	}
}