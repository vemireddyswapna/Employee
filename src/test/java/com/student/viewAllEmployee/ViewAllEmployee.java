package com.student.viewAllEmployee;

	import static io.restassured.RestAssured.*;
	import static org.hamcrest.Matchers.*;

	import org.testng.annotations.Test;

	public class ViewAllEmployee {

	    @Test
	    public void TC_EMP_GET_01_ViewAllEmployees() {

	        // Base URI
	        baseURI = "http://localhost:8080";

	        // GET request to fetch all employees
	        given()
	        .when()
	            .get("/employees")
	        .then()
	            .statusCode(200)                 // Verify HTTP 200 OK
	            .body("size()", greaterThan(0)); // Verify employee list is not empty

	        System.out.println("All employees displayed successfully");
	    }
	}


