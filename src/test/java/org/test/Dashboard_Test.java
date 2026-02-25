package org.test;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import Pages.Dashboard_Page;

public class Dashboard_Test {

	private WebDriver driver;

	private Dashboard_Page dash;

	@BeforeClass
	public void setUp() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));

		driver.get("https://project3.qualibytes.com/");
		dash = new Dashboard_Page(driver);

	}

	@Test(priority = 1)
	public void userRegistration() {
		dash.goToRegisterPage();
		dash.registerUserName("244460@gmail.com");
		dash.clickRegisterButton();

		String actualMessage = dash.getRegisteredMessage();
		Assert.assertTrue(actualMessage.contains("Hello"), "Registration failed");
	}

	@Test(priority = 2)
	public void addProduct() {
		dash.add();

		String actualMessage = dash.getAddToCartMessage();
		Assert.assertTrue(actualMessage.contains("View"), "product not added!");
	}

	@Test(priority = 3)
	public void viewProduct() {
		String actualMessage = dash.getViewCartMessage();
		String expectedMessage = "Cart";

		Assert.assertEquals(actualMessage, expectedMessage, "can't view the product");
	}

	@Test(priority = 4)
	public void removeItemFromCart() {
		dash.removeprod();

		String actualMessage = dash.getDeleteProductMessage();
		String expectedMessage = "No products in the cart.";

		Assert.assertEquals(actualMessage, expectedMessage, "can't remove the item");
	}

	@Test(priority = 5)
	public void addProductToWishlist() {
		dash.addToWishlist();

		String actualMessage = dash.getProductAddedToWishlistMessage();
		String expectedMessage = "product added!";
		Assert.assertEquals(actualMessage, expectedMessage, "Product not added to the cart");
	}

	@AfterClass
	public void tearDown() {
		driver.quit();
	}

}
