package main;

import static io.restassured.RestAssured.*;

import org.testng.Assert;

import io.restassured.path.json.JsonPath;

public class GraphQLScript {

	public static void main(String[] args) {
		
		String res=given().log().all().header("Content-Type","application/json").body("{\"query\":\"query ($characterId: Int!,$locationId: Int!, $episodeId: Int!) {\\n  \\n  character(characterId: $characterId) {\\n    id\\n    name\\n    gender\\n    status\\n    image\\n    type\\n    species\\n    origin\\n    {\\n      name\\n      id\\n    }\\n  }\\n  \\n  location(locationId: $locationId) {\\n    name\\n    dimension\\n    id\\n    type\\n    dimension\\n  }\\n  \\n  episode(episodeId: $episodeId)\\n  {\\n    id\\n    name\\n    air_date\\n    created\\n    episode\\n  }\\n}\\n\",\"variables\":{\"locationId\":24638,\"characterId\":17755,\"episodeId\":16622}}").
		when().post("https://rahulshettyacademy.com/gq/graphql")
		.then().extract().response().asString();
		
		System.out.println(res);
		
		JsonPath js=new JsonPath(res);
		String charName=js.getString("data.character.name");
		Assert.assertEquals(charName, "Mr. Perfect");
		
        // mutation
		String res1=given().log().all().header("Content-Type","application/json").body("{\"query\":\"mutation($locationName: String!,$characterName: String!,$episodeName: String!)\\n{\\n  createLocation(location: {name:$locationName,type:\\\"SouthZone\\\",dimension:\\\"234\\\"})\\n  {\\n    id\\n  }\\n  \\n  createCharacter(character: {name:$characterName,type:\\\"Macho\\\",status:\\\"Alive\\\",species:\\\"Fantacy\\\",gender:\\\"male\\\",image:\\\"png\\\",originId:24620,locationId:24620})\\n  {\\n    id\\n  }\\n  \\n  createEpisode(episode: {name:$episodeName,air_date:\\\"June 1990\\\",episode:\\\"NetFlix\\\"})\\n  {\\n    id\\n  }\\n \\n}\",\"variables\":{\"locationName\":\"Yellapur\",\"characterName\":\"Mr. Perfect\",\"episodeName\":\"Manifest\"}}").
				when().post("https://rahulshettyacademy.com/gq/graphql")
				.then().extract().response().asString();
				
				System.out.println(res1);
				JsonPath js1=new JsonPath(res1);
				
	}

}
