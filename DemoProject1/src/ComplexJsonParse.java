import org.testng.Assert;

import files.payload;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {
	public static void main(String[] args) {
		
		JsonPath js=new JsonPath(payload.CoursePrice());
		
		int count = js.getInt("courses.size()");
		System.out.println(count);
		
		int totalAmount=js.getInt("dashboard.purchaseAmount");
		System.out.println(totalAmount);
		
		
		String titleFirstCourse=js.get("courses[0].title");
		System.out.println(titleFirstCourse);
		
		
		for(int i=0;i<count;i++)
		{
			String courseName=js.get("courses["+i+"].title");
			int coursePrice=js.getInt("courses["+i+"].price");
			int courseCopies=js.getInt("courses["+i+"].copies");
			System.out.println(courseName+" Price is: "+coursePrice+" and Total Copies Sold: "+courseCopies);
		}
		
		for(int i=0;i<count;i++)
		{
			String courseName=js.get("courses["+i+"].title");
			if(courseName.equalsIgnoreCase("RPA")) 
			{
				int courseCopies=js.getInt("courses["+i+"].copies");
				System.out.println(courseCopies);
				break;
			}
		
	}
		
		
		

}
}
