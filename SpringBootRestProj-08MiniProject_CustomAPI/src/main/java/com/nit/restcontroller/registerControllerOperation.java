package com.nit.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders; // ✅ correct import
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//@Component
public class registerControllerOperation implements CommandLineRunner {

	@Autowired
	private RestTemplate template;

	@Override
	public void run(String... args) throws Exception {

		// Base URL
		String serviceUrl = "http://localhost:4041/RestMiniProject/Tourist-api/Register";

		// JSON Body
		String json = """
				{
				  "tname": "Banda Kumar",
				  "city": "Hyderabad",
				  "packageType": "Gold",
				  "burget": 25000.0
				}
				""";

		// Http Headers
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.APPLICATION_JSON);

		// HttpEntity (Body + Headers)
		HttpEntity<String> entity = new HttpEntity<>(json, headers);

		// POST Request
		ResponseEntity<String> response = template.postForEntity(serviceUrl, entity, String.class);

		// Response
		System.out.println("Response Body :: " + response.getBody());

		System.out.println("Response Headers :: " + response.getHeaders());
		System.out.println("Response StatusCode :: " + response.getStatusCode());
		System.exit(0);
	}
}