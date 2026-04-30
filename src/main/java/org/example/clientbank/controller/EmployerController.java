package org.example.clientbank.controller;

import jakarta.validation.Valid;
import org.example.clientbank.dto.request.EmployerRequest;
import org.example.clientbank.dto.response.EmployerResponse;
import org.example.clientbank.facade.EmployerFacade;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/employers")
public class EmployerController {
    private final EmployerFacade employerFacade;

    public EmployerController(EmployerFacade employerFacade) {
        this.employerFacade = employerFacade;
    }

    @GetMapping
    public ResponseEntity<List<EmployerResponse>> getAllEmployers() {
        return ResponseEntity.ok(employerFacade.getAllEmployers());
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployerResponse> getEmployer(@PathVariable Long id) {
        EmployerResponse employer = employerFacade.getEmployer(id);
        return employer == null ? ResponseEntity.notFound().build() : ResponseEntity.ok(employer);
    }

    @PostMapping
    public ResponseEntity<EmployerResponse> createEmployer(@Valid @RequestBody EmployerRequest body) {
        return ResponseEntity.status(HttpStatus.CREATED).body(employerFacade.createEmployer(body));
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployerResponse> updateEmployer(@PathVariable Long id,
                                                           @Valid @RequestBody EmployerRequest body) {
        return ResponseEntity.ok(employerFacade.updateEmployer(id, body));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteEmployer(@PathVariable Long id) {
        employerFacade.deleteEmployer(id);
        return ResponseEntity.noContent().build();
    }

    @PostMapping("/{employerId}/customers/{customerId}")
    public ResponseEntity<Void> addCustomerToEmployer(@PathVariable Long employerId, @PathVariable Long customerId) {
        return employerFacade.addCustomerToEmployer(customerId, employerId)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }

    @DeleteMapping("/{employerId}/customers/{customerId}")
    public ResponseEntity<Void> removeCustomerFromEmployer(@PathVariable Long employerId, @PathVariable Long customerId) {
        return employerFacade.removeCustomerFromEmployer(customerId, employerId)
                ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
