package test;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import pojo.AddProductResponse;
import pojo.LoginRequest;
import pojo.LoginResponse;
import pojo.orderDetail;
import pojo.orders;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

public class EcommerceLoginTest {

	public static void main(String[] args) {

		RequestSpecification sp = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).build();

		LoginRequest loginRequest = new LoginRequest();
		loginRequest.setUserEmail("sanjay.bhatv@gmail.com");
		loginRequest.setUserPassword("Parmana@007");

		RequestSpecification reqLogin = given().relaxedHTTPSValidation(). log().all().spec(sp).body(loginRequest);

		LoginResponse loginResponse = reqLogin.when().log().all().post("/api/ecom/auth/login").then().log().all()
				.extract().response().as(LoginResponse.class);

		System.out.println(loginResponse.getToken());
		String token = loginResponse.getToken();
		System.out.println(loginResponse.getUserId());
		String userid = loginResponse.getUserId();

		// Add Product
		RequestSpecification addProductBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("authorization", token).build();

		RequestSpecification reqAddProduct = given().log().all().spec(addProductBaseReq).param("productName", "Laptop")
				.param("productAddedBy", userid).param("productCategory", "fashion")
				.param("productSubCategory", "shirts").param("productPrice", "14500")
				.param("productDescription", "Lenovo").param("productFor", "men")
				.multiPart("productImage", new File("C://Users//Sanjay Bhat//Desktop//laptop.png"));

		AddProductResponse addproductResponse = reqAddProduct.when().post("/api/ecom/product/add-product").then().log()
				.all().extract().response().as(AddProductResponse.class);

		System.out.println(addproductResponse.getProductId());
		String productId = addproductResponse.getProductId();
		System.out.println(addproductResponse.getMessage());

		// CREATE A product
		RequestSpecification createOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("authorization", token).setContentType(ContentType.JSON).build();

		orderDetail orderdetail = new orderDetail();
		orderdetail.setCountry("India");
		orderdetail.setProductOrderId(productId);

		List<orderDetail> orderDetailList = new ArrayList<orderDetail>();

		orders orders = new orders();
		orders.setOrders(orderDetailList);

		RequestSpecification createorderReq = given().log().all().spec(createOrderBaseReq).body(orders);

		String responseAddOrder = createorderReq.post("/api/ecom/order/create-order").then().log().all().extract()
				.response().asString();
		System.out.println(responseAddOrder);

		// delete product
		RequestSpecification deleteOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("authorization", token).setContentType(ContentType.JSON).build();

		RequestSpecification deleteorderReq = given().log().all().spec(deleteOrderBaseReq).pathParam("productId",
				productId);

		String responsedeleteOrder = deleteorderReq.when()
				.delete("https://rahulshettyacademy.com/api/ecom/product/delete-product/{productId}").then().log().all()
				.extract().response().asString();

		JsonPath js = new JsonPath(responsedeleteOrder);
		String deleteMessage = js.get("message");
		System.out.println(deleteMessage);
		Assert.assertEquals("Product Deleted Successfully", deleteMessage);

	}

}
