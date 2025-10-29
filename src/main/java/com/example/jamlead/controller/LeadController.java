package com.example.jamlead.controller;

import com.example.jamlead.dto.LeadRequest;
import com.example.jamlead.service.LeadSubmissionService;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/leads")
public class LeadController {

    private final LeadSubmissionService service;

    public LeadController(LeadSubmissionService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<?> submitLead(@Valid @RequestBody LeadRequest lead, BindingResult br) {
        if (br.hasErrors()) {
            Map<String, Object> err = new HashMap<>();
            err.put("error", "validation_failed");
            err.put("details", br.getFieldErrors().stream().map(f -> f.getField() + ": " + f.getDefaultMessage()).toList());
            return ResponseEntity.badRequest().body(err);
        }
        Map<String, Object> response = service.submitLead(
                lead.getName(),
                lead.getLname(),
                lead.getEmail(),
                lead.getPhone()
        );

        if (response.containsKey("error")) {
            return ResponseEntity.internalServerError().body(response);
        }
        return ResponseEntity.ok(response);
    }
}
