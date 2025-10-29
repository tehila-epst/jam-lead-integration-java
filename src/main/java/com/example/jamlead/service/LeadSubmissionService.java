package com.example.jamlead.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.HttpStatusCodeException;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class LeadSubmissionService {

    private static final Logger log = LoggerFactory.getLogger(LeadSubmissionService.class);

    private final RestTemplate restTemplate;

    @Value("${leadim.form:#{null}}")
    private String lmForm;
    @Value("${leadim.key:#{null}}")
    private String lmKey;
    @Value("${leadim.base-url:https://api.lead.im/v2/submit}")
    private String baseUrl;

    public LeadSubmissionService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public Map<String, Object> submitLead(String name, String lname, String email, String phone) {
        MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
        formData.add("lm_form", lmForm);
        formData.add("lm_key", lmKey);
        formData.add("lm_redirect", "no");
        formData.add("name", name);
        if (lname != null) formData.add("lname", lname);
        if (email != null) formData.add("email", email);
        formData.add("phone", phone);

        HttpHeaders headers = new HttpHeaders();
        headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);

        HttpEntity<MultiValueMap<String, String>> requestEntity = new HttpEntity<>(formData, headers);

        log.info("Submitting lead to Lead.im: url={}, params={}", baseUrl, formData);

        try {
            String response = restTemplate.postForObject(baseUrl, requestEntity, String.class);
            log.info("Lead.im response: {}", response);
            Map<String, Object> result = new HashMap<>();
            result.put("result", "LEAD_SUBMITTED");
            result.put("data", response);
            return result;
        } catch (HttpStatusCodeException e) {
            log.error("Lead.im error: status={}, body={}", e.getStatusCode(), e.getResponseBodyAsString());
            Map<String, Object> err = new HashMap<>();
            err.put("error", "Lead submission failed");
            err.put("status", e.getStatusCode().value());
            err.put("body", e.getResponseBodyAsString());
            return err;
        } catch (Exception e) {
            log.error("Lead.im submission exception", e);
            Map<String, Object> err = new HashMap<>();
            err.put("error", "Lead submission failed");
            err.put("message", e.getMessage());
            return err;
        }
    }
}
