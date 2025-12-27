package com.ListBoxItem;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import Utility.Helper;

public class ListBox {
  public WebDriver driver;
	@Test
	public void Alerts() throws InterruptedException {
	   driver=Helper.startBrowser("Chrome");
	   driver.get("https://testautomationpractice.blogspot.com/");
	   driver.manage().window().maximize();
	   
	   WebElement Country_DropDown=driver.findElement(By.id("country"));
	   
	   Select countrylist =new Select(Country_DropDown);
	   countrylist.selectByIndex(9);
	   Thread.sleep(5000);
	   
	   WebElement option=countrylist.getFirstSelectedOption();
	   String countryindex=option.getText();
	   System.out.println(countryindex);
	   
	   List<WebElement> country_list= countrylist.getOptions();
	   int total_country=country_list.size();
	   System.out.println("Total Country count in Dropdown List:"+total_country);
	   
	   for(WebElement ele: country_list) {
		   String country_name=ele.getText();
		   System.out.println("Country Names are: "+country_name);
	   }
	   driver.quit();
	   
	}   
}
