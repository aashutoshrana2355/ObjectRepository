package com.ObjectRepository;

import java.time.Duration;

import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import obj.Utility.ConfigFileReader;

public class ObjectRepository {
	@Test
	public void ConfigRead()throws Exception
	{
		ConfigFileReader config = new ConfigFileReader();
		WebDriver driver = (WebDriver) new ChromeDriver();
		driver.get(config.getAppURL());
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.id(config.UName())).sendKeys(config.ExcelPathU());
		driver.findElement(By.id(config.PWord())).sendKeys(config.ExcelPathP());
		Thread.sleep(5000);
		driver.findElement(By.xpath(config.SignButton())).click();
		
		
	}
}
