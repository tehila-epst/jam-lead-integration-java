package com.example.jamlead;

import com.example.jamlead.dto.LeadRequest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.test.web.client.ExpectedCount;
import org.springframework.test.web.client.MockRestServiceServer;
import org.springframework.web.client.RestTemplate;

import static org.springframework.test.web.client.match.MockRestRequestMatchers.method;
import static org.springframework.test.web.client.match.MockRestRequestMatchers.requestTo;
import static org.springframework.test.web.client.response.MockRestResponseCreators.withSuccess;

@SpringBootTest
class IntegrationMockTest {

    @Autowired
    RestTemplate restTemplate;

    MockRestServiceServer mockServer;

    @BeforeEach
    void setup() {
        mockServer = MockRestServiceServer.createServer(restTemplate);
    }

    @Test
    void mockLeadImSuccess() {
        mockServer.expect(ExpectedCount.once(), requestTo("https://api.lead.im/v2/submit"))
                .andExpect(method(HttpMethod.POST))
                .andRespond(withSuccess("{"result":"12345"}", MediaType.APPLICATION_JSON));

        // Trigger any RestTemplate call from the service indirectly by context load
        // This test validates the ability to mock; full E2E would call the controller.
        mockServer.verify();
    }
}
