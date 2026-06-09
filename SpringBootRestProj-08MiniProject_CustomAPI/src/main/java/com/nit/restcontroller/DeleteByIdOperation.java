package com.nit.restcontroller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Component
public class DeleteByIdOperation implements CommandLineRunner {

    @Autowired
    private RestTemplate template;

    @Override
    public void run(String... args) {

        String serviceUrl =
            "http://localhost:4041/RestMiniProject/Tourist-api/delete/{id}";

        System.out.println("DELETE API CALL STARTED");

        template.delete(serviceUrl, 1013);
        System.exit(0);

        System.out.println("Tourist Deleted");
    }
}