package com.PhoneCheck.demo;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
public class PhoneController {

    private final NumverifyService numverifyService;
    private final PhoneRecordRepository repository;

    public PhoneController(NumverifyService numverifyService,
                           PhoneRecordRepository repository) {
        this.numverifyService = numverifyService;
        this.repository = repository;
    }

    @GetMapping("/api/phones/validate")
    public ResponseEntity<?> validatePhone(
            @RequestParam String number,
            @RequestParam(required = false) String name) {

        if (number == null || number.trim().isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorResponse(400, "Phone number is required"));
        }

        try {
            PhoneValidationResponse response =
                    numverifyService.validatePhone(number);

            if (response != null && response.isValid()) {
                repository.save(new PhoneRecord(name, response));
            }

            return ResponseEntity.ok(response);

        } catch (RuntimeException e) {

            ErrorResponse error = new ErrorResponse(500, e.getMessage());

            return ResponseEntity
                    .status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(error);
        }
    }

    @GetMapping("/api/phones")
    public List<PhoneRecord> getAllPhones() {
        return repository.findAll();
    }

    @DeleteMapping("/api/phones/{id}")
    public ResponseEntity<Void> deletePhone(@PathVariable Long id) {
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}