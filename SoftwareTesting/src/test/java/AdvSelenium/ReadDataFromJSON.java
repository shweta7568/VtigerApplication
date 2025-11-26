package AdvSelenium;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;

import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.testng.annotations.Test;

public class ReadDataFromJSON {
	@Test
	public void ReadDataFromJSON() throws IOException, IOException, ParseException {
		
		//Step:1Parse JSON physical file into java object using jsonparse class
		JSONParser parser = new JSONParser();
		Object obj = parser.parse(new FileReader("C:\\Users\\Admin\\Desktop\\Tekpyramid\\appCommonData.json"));
		//step2:Convert java object in to json object using casting
		JSONObject map = (JSONObject)obj;
		//step3: Get the value from json value from key
		System.out.println(map.get("Url"));
		System.out.println(map.get("Browser"));
		System.out.println(map.get("UserName"));
		System.out.println(map.get("Password"));
		System.out.println(map.get("TimeOut"));
		
		
		
		
	}

}
