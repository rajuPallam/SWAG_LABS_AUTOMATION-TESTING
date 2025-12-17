package Features;
import org.openqa.selenium.chrome.ChromeDriver;
import io.cucumber.java.en.*;
public class Page_Obj_Model {
	ChromeDriver driver;
	
	@When("open the browser")
	public void OpenBrowser()
	{
		 driver = new ChromeDriver();
		 driver.manage().window().maximize();
		
	}
	@And("launch the swag labs site")
	public void OpenSite()
	{
		driver.get("https://www.saucedemo.com/inventory.html");
	}
	
	@Then("enter the{string}")
	public void Loginpage(String data) throws InterruptedException
	{
		Step_Def_Logic_File sdf = new Step_Def_Logic_File(driver);
		sdf.Loginpage(data);
		Thread.sleep(3000);
	}
	
	@And("Enter the{string}")
	public void Loginpage1(String data) throws InterruptedException
	{
		Step_Def_Logic_File sdf = new Step_Def_Logic_File(driver);
		sdf.Loginpage1(data);
		Thread.sleep(3000);
	}
	@Then("click the login button")
	public void LoginButton() throws InterruptedException
	{
		Step_Def_Logic_File sdf = new Step_Def_Logic_File(driver);
		sdf.LoginButtons();
//		sdf.RemoveAlert();
		Thread.sleep(4000);
//		sdf.RemoveAlert();
		
	}
	
	@And("addTo cart Product")
	public void AddcartButton() throws InterruptedException
	{
		Step_Def_Logic_File sdf = new Step_Def_Logic_File(driver);
		sdf.AddToCart();
		Thread.sleep(4000);
	}
	
	@Then("Remove the product")
	public void RemovecartButton() throws InterruptedException
	{
		Step_Def_Logic_File sdf = new Step_Def_Logic_File(driver);
//		driver.switchTo().defaultContent();
		sdf.OpenToCart();
		Thread.sleep(5000);
		sdf.CheckOut();
		sdf.Firstname();
		Thread.sleep(3000);
		sdf.Lastname();
		Thread.sleep(3000);
		sdf.ZipCode();
		Thread.sleep(3000);
	
		sdf.Continues();
//		driver.switchTo().defaultContent();
		Thread.sleep(3000);
//		driver.switchTo().defaultContent();
		sdf.Finish();
//		driver.switchTo().defaultContent();
		Thread.sleep(3000);
//		driver.switchTo().defaultContent();
		sdf.HomePage();
//		driver.switchTo().defaultContent();
		Thread.sleep(3000);
	}
	
	
	@Then("Close the Browser")
	public void CloseBrowser() throws InterruptedException
	{
		Thread.sleep(4000);
		driver.quit();
	}
}





