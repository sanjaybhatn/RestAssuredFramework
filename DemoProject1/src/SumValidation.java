import org.testng.Assert;
import org.testng.annotations.Test;

import files.payload;
import io.restassured.path.json.JsonPath;

public class SumValidation {

	@Test
	public void sumofCourses() {
		JsonPath js = new JsonPath(payload.CoursePrice());
		int totalAmount = js.getInt("dashboard.purchaseAmount");
		int expectedSum = 0;
		int count = js.getInt("courses.size()");
		for (int i = 0; i < count; i++) {
			int coursePrice = js.getInt("courses[" + i + "].price");
			int courseCopies = js.getInt("courses[" + i + "].copies");
			expectedSum = expectedSum + (coursePrice * courseCopies);

		}

		System.out.println(expectedSum);
		Assert.assertEquals(expectedSum, totalAmount);

	}
}
