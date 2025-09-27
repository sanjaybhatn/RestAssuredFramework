import static io.restassured.RestAssured.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;
import pojo.api;
import pojo.getSource;
import pojo.webAutomation;

public class OAuthTest {

	public static void main(String[] args) {
String[] CourseTitle= {"Selenium Webdriver Java","Cypress","Protractor"};
		String response = given()
				.formParam("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
				.formParam("client_secret", "erZOWM9g3UtwNRj340YYaK_W").formParam("grant_type", "client_credentials")
				.formParam("scope", "trust").when().log().all()
				.post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();

		System.out.println(response);
		JsonPath js = new JsonPath(response);

		String accessToken = js.getString("access_token");

		getSource gc = given().queryParam("access_token", accessToken).when().log().all()
				.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails").as(getSource.class);

		System.out.println(gc.getLinkedIn());
		System.out.println(gc.getInstructor());
		System.out.println(gc.getExpertise());
		System.out.println(gc.getServices());
		System.out.println(gc.getUrl());

		System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());
        
		List<api> apiCourse = gc.getCourses().getApi();
		for (int i = 0; i < apiCourse.size(); i++) {
			if (apiCourse.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing")) {
				System.out.println(apiCourse.get(i).getPrice());
			}
		}
		ArrayList<String> s=new ArrayList<String>();
		List<webAutomation> webautomationCourses = gc.getCourses().getWebAutomation();
		for (int i = 0; i < webautomationCourses.size(); i++) {
			s.add(webautomationCourses.get(i).getCourseTitle());
		}
		
	      List<String> s1=Arrays.asList(CourseTitle);
	      Assert.assertTrue(s.equals(s1));

	}

}
