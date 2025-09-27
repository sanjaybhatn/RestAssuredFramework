
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import files.ReUsableMethods;
import files.payload;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import static io.restassured.RestAssured.*;

public class DynamicJson {

	@Test(dataProvider = "BooksData")
	public void addBook(String isbn, String aisle) {
		RestAssured.baseURI = "http://216.10.245.166";
		String resp = given().header("Content-Type", "application/json").body(payload.addBook(isbn, aisle)).when()
				.post("/Library/Addbook.php").then().assertThat().statusCode(200).extract().response().asString();
		JsonPath js = ReUsableMethods.rawToJson(resp);
		String id = js.get("ID");
		System.out.println(id);

	}
	
	
	@Test(dataProvider = "BooksData")
	public void DeleteBook(String isbn, String aisle) {
		RestAssured.baseURI = "http://216.10.245.166";
		String resp = given().header("Content-Type", "application/json").body(payload.deleteBook(isbn, aisle)).when()
				.post("/Library/DeleteBook.php").then().assertThat().statusCode(200).extract().response().asString();
		JsonPath js = ReUsableMethods.rawToJson(resp);
		String msg = js.getString("msg");
		System.out.println(msg);

	}

	@DataProvider(name = "BooksData")
	public Object[][] getData() {
		return new Object[][] { { "ttte", "6756" }, { "rrhdg", "5647" }, { "tgdfgg", "6756" } };
	}
}
