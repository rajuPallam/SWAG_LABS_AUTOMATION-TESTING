package Features;

//import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
//import org.openqa.selenium.interactions.Actions;

public class Step_Def_Logic_File {
	ChromeDriver driver;
	private By Username=By.xpath("//input[@type='text']");
	private By Password=By.xpath("//input[@type='password']");
	private By LoginButton=By.xpath("//input[@type='submit']");
	private By AddtoCart = By.xpath("//button[@name='add-to-cart-sauce-labs-backpack']");
	private By OpenCart = By.xpath("//a[@class='shopping_cart_link']");
	private By checkOut = By.xpath("//button[@name='checkout']");
	private By FirstName = By.xpath("//input[@name='firstName']");
	private By LastName = By.xpath("//input[@name='lastName']");
	private By zipCode = By.xpath("//input[@name='postalCode']");
	private By Continuecode = By.xpath("//input[@name='continue']");
	private By Finishing = By.xpath("//button[@name='finish']");
	private By BacktoHome = By.xpath("//button[@name='back-to-products']");
	
	Step_Def_Logic_File(ChromeDriver driver)
	{
		this.driver=driver;
	}
	public void Loginpage(String data)
	{
		WebElement we =driver.findElement(Username);
		we.sendKeys(data);
	}
	public void Loginpage1(String data)
	{
		WebElement we =driver.findElement(Password);
		we.sendKeys(data);
	}
	
	public void LoginButtons()
	{
		WebElement we =driver.findElement(LoginButton);
//		we.click();
		Actions act = new Actions(driver);
		act.moveToElement(we).pause(200).click().perform();
	}
	
	public void AddToCart()
	{
		WebElement we =driver.findElement(AddtoCart);
		we.click();
	}
	
	public void OpenToCart()
	{
		WebElement we =driver.findElement(OpenCart);
		we.click();
	}
	
	public void CheckOut()
	{
		WebElement we =driver.findElement(checkOut);
		we.click();
	}
	
	public void Firstname()
	{
		WebElement we =driver.findElement(FirstName);
		we.sendKeys("raju");
	}
	
	public void Lastname()
	{
		WebElement we =driver.findElement(LastName);
		we.sendKeys("kumar");
	}
	public void ZipCode()
	{
		WebElement we =driver.findElement(zipCode);
		we.sendKeys("516269");
	}
	
	public void Continues()
	{
		WebElement we =driver.findElement(Continuecode);
//		we.click();
		Actions act = new Actions(driver);
		act.moveToElement(we).pause(200).click().perform();

	}
	public void Finish()
	{
		WebElement we =driver.findElement(Finishing);
		we.click();
	}
	public void HomePage()
	{
		WebElement we =driver.findElement(BacktoHome);
		we.click();
	}
	
	
	
}
