package AdvSelenium;

import org.testng.annotations.Test;
import org.testng.xml.XmlTest;

public class ReadDataFromXML {
	@Test
	public void readDataFromXML(XmlTest test) {
		System.out.println("Execute ReadDataFromXML");
		System.out.println(test.getParameter("browser"));
		System.out.println(test.getParameter("url"));
		System.out.println(test.getParameter("username"));
		System.out.println(test.getParameter("password"));
		
		
		
	}

}
