package com.nit.restcontroller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.client.HttpComponentsClientHttpRequestFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

//@Component
public class UpdateOperation implements CommandLineRunner {

    @Autowired
    private RestTemplate template;

    @Override
    public void run(String... args) throws Exception {

        // Base URL
        String serviceUrl = "http://localhost:4041/RestMiniProject/Tourist-api/update/{id}/{name}/{city}";

        // Enable PUT/PATCH support
        template.setRequestFactory(new HttpComponentsClientHttpRequestFactory());

        // Call PUT (no response expected)
        template.put(serviceUrl, null, 1020, "AAAKKA", "TG");

        System.out.println("Update Done Successfully");

        System.exit(0);
    }
}