package seleniumBasics;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

public class HandlingDropdown extends Base{
	public void verifyDropdown() {
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement dropdown1=driver.findElement(By.id("dropdowm-menu-1"));
		Select select = new Select(dropdown1);
		//select.selectByIndex(1);
		//select.selectByValue("python");
		select.selectByVisibleText("SQL");
	}
	public void verifyChecBox() { 
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement checkbox= driver.findElement(By.xpath("//input[@value='option-2']"));
		checkbox.click();
		System.out.println(checkbox.isSelected());
	}
	public void verifyRadioButton() {
		driver.navigate().to("https://www.webdriveruniversity.com/Dropdown-Checkboxes-RadioButtons/index.html");
		WebElement radiobutton= driver.findElement(By.xpath("//input[@value='yellow']"));
		radiobutton.click();
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		HandlingDropdown handlingDropdown = new HandlingDropdown();
		handlingDropdown.initializeBrowser();
		//handlingDropdown.verifyDropdown();
		handlingDropdown.verifyChecBox();
		//handlingDropdown.verifyRadioButton();
	}

}
