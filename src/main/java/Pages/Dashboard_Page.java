package Pages;

import java.time.Duration;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Dashboard_Page {

	private WebDriver driver;
	private WebDriverWait wait;

	@FindBy(css = ".fa.fa-user-circle")
	private WebElement userIcon;

	@FindBy(xpath = "//span[text()='Login']")
	private WebElement Login;

	@FindBy(id = "reg_email")
	private WebElement registerEmail;

	@FindBy(xpath = "//button[text()='Register']")
	private WebElement registerButton;

	@FindBy(xpath = "//a[@aria-label[contains(.,'Add to cart')]]")
	private WebElement addtocart;

	@FindBy(xpath = "//i[@class='fa fa-shopping-basket']")
	private WebElement cart;
	
	@FindBy(xpath = "//a[@class='button wc-forward']")
	private WebElement viewCartI;

	@FindBy(xpath = "//a[@class='remove remove_from_cart_button']")
	private WebElement remove;


	@FindBy(xpath = "//img[@class='custom-logo']")
	private WebElement logo;

	@FindBy(xpath = "//p[contains(text(),'Hello')]")
	private WebElement registeredMessage;

	@FindBy(xpath = "//a[@class='added_to_cart wc-forward']")
	private WebElement addToCartMessage;

	@FindBy(xpath = "//h1[@class='entry-title']")
	private WebElement cartHeading;



	@FindBy(xpath = "//p[text()='No products in the cart.']")
	private WebElement deleteProductMessage;

	@FindBy(xpath = "(//li[contains(@class,'product')])[1]")
	private WebElement productCard;


	@FindBy(xpath = "(//a[contains(@class,'add_to_wishlist')])[1]")
	private WebElement wishlistButton;


	@FindBy(xpath = "//ul[contains(@class,'woocommerce-message')]/li")
	private WebElement addedToWishListMessage;


	public Dashboard_Page(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		PageFactory.initElements(driver, this);
	}

	public void goToRegisterPage() {
		wait.until(ExpectedConditions.elementToBeClickable(userIcon)).click();

		WebElement w = wait.until(ExpectedConditions.elementToBeClickable(Login));
		w.click();
	}

	public void registerUserName(String email) {
		wait.until(ExpectedConditions.visibilityOf(registerEmail)).sendKeys(email);
	}

	public void clickRegisterButton() {
		wait.until(ExpectedConditions.visibilityOf(registerButton)).click();
	}

	public void add() {
		logo.click();
		wait.until(ExpectedConditions.elementToBeClickable(addtocart)).click();
	}

	public void view() {
		wait.until(ExpectedConditions.elementToBeClickable(cart)).click();
		wait.until(ExpectedConditions.elementToBeClickable(viewCartI)).click();
	}

	public void removeprod() {
		wait.until(ExpectedConditions.elementToBeClickable(cart)).click();
		wait.until(ExpectedConditions.elementToBeClickable(remove)).click();
	}

	public String getRegisteredMessage() {
		String m1 = wait.until(ExpectedConditions.visibilityOf(registeredMessage)).getText();
		System.out.println(m1);
		return m1;

	}

	public String getAddToCartMessage() {
		String m2 = wait.until(ExpectedConditions.visibilityOf(addToCartMessage)).getText();
		System.out.println(m2);
		return m2;
	}

	
	public String getViewCartMessage() {
	    String m3 = wait.until(ExpectedConditions.visibilityOf(cartHeading)).getText();
	    return m3;
	}


	public String getDeleteProductMessage() {
		String m4 = wait.until(ExpectedConditions.visibilityOf(deleteProductMessage)).getText();
		System.out.println(m4);
		return m4;
	}

	public void addToWishlist() {
		try {
			Actions actions = new Actions(driver);
			actions.moveToElement(productCard).perform(); // hover

			// Try normal click first, fallback to JS click if needed
			try {
				wishlistButton.click();
			} catch (Exception e) {
				((JavascriptExecutor) driver).executeScript("arguments[0].click()", wishlistButton);
			}

			wait.until(ExpectedConditions.visibilityOf(addedToWishListMessage));
			System.out.println("Product added to wishlist!");

		} catch (Exception e) {
			System.out.println("Error while adding to wishlist: " + e.getMessage());
		}
	}

	public String getProductAddedToWishlistMessage() {
		WebElement messageElement = wait.until(ExpectedConditions.visibilityOf(addedToWishListMessage));
		String message = messageElement.getText();
		return message;
	}

}
