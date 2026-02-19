package com.training.demo;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.Cookie;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class CookiesDemoTest {
	
private WebDriver driver;
	
	@BeforeClass
	public void setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(30));	
	}
	
	@Test
	public void adAndDeleteCookies_demo()  {
		
		//Should open the domain first, otherwise adding cookie fails(InavalidCookieDomainException)
		driver.get("https://the-internet.herokuapp.com/");
		
		//Add a cookie
		Cookie myCookie = new Cookie("testerCookie","Geetha123");
		driver.manage().addCookie(myCookie);
		
		//Verify cookie is added
		Cookie fetched = driver.manage().getCookieNamed("testerCookie");
		Assert.assertNotNull(fetched, "Cookie was NOT added!");
		Assert.assertEquals(fetched.getValue(),"Geetha123","Cookie value mismatch!");
		
		System.out.println("Added cookie: " + fetched);
		
		//Print all cookies
		Set<Cookie> all = driver.manage().getCookies();
		System.out.println("Total cookies now: " + all.size());
		for(Cookie c : all) {
			System.out.println("Cookie -> " + c.getName() + "=" + c.getValue());
		}
		
		//Delete cookie by name
		driver.manage().deleteCookieNamed("testerCookie");

Cookie afterDelete = driver.manage().getCookieNamed("testerCookie");
        Assert.assertNull(afterDelete, "Cookie still present after deletion!");
        System.out.println("Cookie 'testerCookie' deleted successfully.");
    }

	
	
	
	
	@Test
	public void cookie_domain_path_demo() {
	    
	    driver.get("https://the-internet.herokuapp.com/");

	    // Create a cookie with specific domain and path
	    Cookie customCookie = new Cookie.Builder("myCookie", "12345")
	            .path("/")                       // cookie valid for entire site
	            // .domain("the-internet.herokuapp.com") // optional, best left unset
	            .build();

	    driver.manage().addCookie(customCookie);

	    // Fetch the cookie
	    Cookie fetched = driver.manage().getCookieNamed("myCookie");

	    // Print domain and path
	    System.out.println("Cookie Name   : " + fetched.getName());
	    System.out.println("Cookie Value  : " + fetched.getValue());
	    System.out.println("Cookie Domain : " + fetched.getDomain());
	    System.out.println("Cookie Path   : " + fetched.getPath());
	}
	
	@AfterClass
	public void teardown() {
		if (driver != null) { 
			driver.quit(); 
			}
		
	}

}
