package com.nit.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;
@Component
public class FindByIdOperation implements CommandLineRunner {
	@Autowired
	private RestTemplate template;

	@Override
	public void run(String... args) throws Exception {
		//prepare Base Url
		String serviceUrl="http://localhost:4041/RestMiniProject/Tourist-api/find/{id}";
		//use getforEntity methods
		ResponseEntity<String> response=template.getForEntity(serviceUrl,String.class,1020);
		//process the Response
		System.out.println("Response Body::"+response.getBody());
		System.out.println("Response Headers::"+response.getHeaders());
		System.out.println("Response StatusCode::"+response.getStatusCode());
		System.exit(0);

	}

}
