package com.nit.restcontroller;

import java.util.Arrays;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

import com.nit.entity.Tourist;

//@Component
public class SaveAll implements CommandLineRunner {

    @Autowired
    private RestTemplate template;

    @Override
    public void run(String... args) throws Exception {

        // Base URL
        String serviceUrl = "http://localhost:4041/RestMiniProject/Tourist-api/saveAll";

        // ✅ Updated Tourist Objects (4 fields required)
        Tourist t1 = new Tourist("Ravi", "Hyderabad", "Gold", 5000.0);
        Tourist t2 = new Tourist("John", "New York", "Platinum", 10000.0);
        Tourist t3 = new Tourist("Anu", "Chennai", "Silver", 3000.0);

        // Convert into List
        List<Tourist> list = Arrays.asList(t1, t2, t3);

        // Send POST request
        ResponseEntity<String> response =
                template.postForEntity(serviceUrl, list, String.class);

        // Print Response
        System.out.println("Response Body: " + response.getBody());
        System.out.println("Status Code: " + response.getStatusCode());
    }
}