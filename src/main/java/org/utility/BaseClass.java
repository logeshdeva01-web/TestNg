package org.utility;

import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {
	
	 public static WebDriver driver;  //----declare driver has a global variable
	 
	 public static WebDriver BrowserLaunch(String browsername) {
		 if(browsername.equalsIgnoreCase("chrome")) {
			 WebDriverManager.chromedriver().setup();
			 driver=new ChromeDriver();
		 }
		 else if(browsername.equalsIgnoreCase("firefox")) {
			 WebDriverManager.firefoxdriver().setup();
			 driver=new FirefoxDriver();
		 }
		 else if(browsername.equalsIgnoreCase("edge")) {
			 WebDriverManager.edgedriver().setup();
			 driver=new EdgeDriver();
		 }
		 else {
			 WebDriverManager.chromedriver().setup();
			 driver=new ChromeDriver();
		 }
		 return driver;
		
}
	 public static void ChromeBrowser() {
		 WebDriverManager.chromedriver().setup();
		 driver=new ChromeDriver();
	}
	 public static void UrlLaunch(String url) {
		 driver.get(url);
		 driver.manage().window().maximize();
	}
	 public static void implicitWait(long secs) {
		driver.manage().timeouts().implicitlyWait(secs, TimeUnit.SECONDS);
	}
	 public static String currenturl() {
		     return driver.getCurrentUrl();
		 
		

	}
	 //---------webElement methods-------
	 
	 public static void sendKeys(WebElement element,String value) {
		 element.sendKeys(value);	 
	}
	 public static void click(WebElement element) {
		 element.click();
	}
	 public static String getTitle() {
		String title = driver.getTitle();
		return title;
	}
	 public static String getAttribute(WebElement element,String value) {
		 String attribute = element.getAttribute(value);
		 return attribute;
		

	}
	 //---------Actions class methods--------
	 
	 public static void draganddrop(WebElement drag,WebElement drop) {        //---mine
		Actions a=new Actions(driver);
		a.dragAndDrop(drag, drop).perform();;
	}
	 public static void contextclick(WebElement rightclick) {
		 Actions a=new Actions(driver);
		 a.contextClick(rightclick).perform();
	}
	 public static void doubleclick(WebElement doubleclick) {
		Actions a=new Actions(driver);
		a.doubleClick(doubleclick).perform();
	}
	 public static void clickandhold(WebElement clickhold,WebElement release) {
		Actions a=new Actions(driver);
		a.clickAndHold(clickhold).release(release).perform();
	}
	 public static void moveToElement(WebElement element) {
		Actions a=new Actions(driver);
		a.moveToElement(element).perform();
	}
	 
	 //-------Select class methods-------
	 
	 public static void selectByIndex(WebElement element,int index) {
		Select s=new Select(element);
		s.selectByIndex(index);
	}
	 public static void selectbyvalue(WebElement element,String value) {
		Select s=new Select(element);
		s.selectByValue(value);
	}
	 public static void selectbyvisibletext(WebElement element,String value) {
		Select s=new Select(element);
		s.selectByVisibleText(value);
	}
	 public static boolean ismultiple(WebElement element) {
		Select s=new Select(element);
		boolean multiple = s.isMultiple();
		return multiple;
	}
	 public static void deselectbyindex(WebElement element,int index) {
		Select s=new Select(element);
		s.deselectByIndex(index);
	}
	 public static void deselectbyvalue(WebElement element,String value) {
		Select s=new Select(element);
		s.deselectByValue(value);
	}
	 public static void deselectbyvisibletext(WebElement element,String value) {
		 Select s=new Select(element);
		 s.deselectByVisibleText(value);
	}
	 public static String getfirstselectedoption(WebElement element) {
		Select s=new Select(element);
		WebElement fs = s.getFirstSelectedOption();
		String text = fs.getText();
		return text;
	}
	 public static List<WebElement> getoptions(WebElement element) {
		Select s=new Select(element);
		List<WebElement> op = s.getOptions();
		return op;
	}
	//----------Alert interface methods-----------
	 
		public static String accept() {
			Alert a=driver.switchTo().alert();
			String text = a.getText();
			a.accept();
			return text;
		}
		public static String dismiss() {
			Alert a=driver.switchTo().alert();
			String text = a.getText();
			a.dismiss();
			return text;
		}
		public static void alertSendKeys(String value) {
			Alert a=driver.switchTo().alert();
			a.sendKeys(value);
			a.accept();

		}
	 
	 //----------Screenshot--------
	 
	 public static void screenshot(String filename) throws IOException {
		TakesScreenshot ts=(TakesScreenshot) driver;
		File src=ts.getScreenshotAs(OutputType.FILE);
		File des=new File(System.getProperty("user.dir")
		+"\\src\\test\\resources\\Screenshot\\"+filename+"-"+System.currentTimeMillis()+".png");
        FileUtils.copyFile(src, des);
	}
	 //-----------JavascriptExecutor---------
	 
	public static void JsSendkeys(WebElement e,String value) {
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("arguments[0].setAttribute('value','"+value+"')", e);

	}
	//-----------frames methods-----
	
	public static void frames(int index) {
		driver.switchTo().frame(index);
	}
	public static void frames(String value) {
		driver.switchTo().frame(value);
	}
	public static void frames(WebElement element) {
		driver.switchTo().frame(element);

	}
	//-----------Windows handling----------
	public static void windowsHandling(String url) {
		driver.switchTo().window(url);
	}
	
	//-----------navigation methods-----
	
	public static void navigationto(String url) {
		driver.navigate().to(url);
	}
	public static void navigationback() {
		driver.navigate().back();
	}
	public static void navigationforward() {
		driver.navigate().forward();
	}
	public static void navigationrefresh() {
		driver.navigate().refresh();
	}
	public static boolean navigationIsDisplayed(WebElement element) {
		boolean displayed = element.isDisplayed();
		return displayed;
	}
	public static boolean navigationIsEnabled(WebElement element) {
		boolean enabled = element.isEnabled();
		return enabled;
	}
	public static boolean navigationIsSelected(WebElement element) {
		boolean selected = element.isSelected();
		return selected;
	}
	//--------WebTable methods--------
	public static WebElement getTable(WebElement element) {
		List<WebElement> table = driver.findElements(By.tagName("table"));
		WebElement webelement = table.get(0);
		return webelement;
		

	}
	

	}

	
	 
	 
	 

