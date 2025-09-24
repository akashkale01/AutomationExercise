package stepDefinations;
import org.openqa.selenium.By;
import org.testng.Assert;
import Pages.HomePage;
import Pages.ProductsPage;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import utils.DriverFactory;

public class ProductSteps {

    HomePage homePage;
    ProductsPage productsPage;
    ProductsPage productDetailPage; // ✅ use correct class

    @When("I click on the Products button")
    public void i_click_on_the_button() {
        productsPage = new ProductsPage(DriverFactory.initDriver());
        productsPage.clickOnProducts();
    }

    @Then("I should land on the {string} page")
    public void i_should_land_on_the_page(String expectedHeaderText) {
        productsPage = new ProductsPage(DriverFactory.initDriver()); // Ensure it's initialized!
        Assert.assertTrue(productsPage.isAllProductsPageVisible(expectedHeaderText), 
            "❌ Page header not visible: " + expectedHeaderText);
    }



    @Then("The product list should be visible")
    public void the_product_list_should_be_visible() {
       
        try {
            
        } catch (Exception e) {
            
       
        }
    }


    @When("I click on {string} for the first product")
    public void i_click_on_for_the_first_product(String text) {
        productsPage.clickFirstProductView();
        productDetailPage = new ProductsPage(DriverFactory.initDriver()); // ✅ initialize here
    }

    @Then("I should be navigated to the product detail page")
    public void i_should_be_navigated_to_the_product_detail_page() {
        Assert.assertTrue(productDetailPage.isProductDetailVisible(), "Product detail page not visible");
    }

    @Then("I should see product details including name, category, price, availability, condition, and brand")
    public void i_should_see_product_details_including_name_category_price_availability_condition_and_brand() {
        Assert.assertTrue(productDetailPage.areAllDetailsPresent(), "Product details not fully visible");
    }
}
