package org.example.jobportalsystem.controller;

import lombok.RequiredArgsConstructor;
import org.aspectj.lang.annotation.DeclareWarning;
import org.example.jobportalsystem.dto.request.CategoryRequest;
import org.example.jobportalsystem.dto.request.EmployerRequest;
import org.example.jobportalsystem.dto.response.CategoryResponse;
import org.example.jobportalsystem.dto.response.EmployerResponse;
import org.example.jobportalsystem.service.CategoryService;
import org.example.jobportalsystem.service.EmployerService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("v1/employer")
@RequiredArgsConstructor
public class EmployerController {
    private final EmployerService employerService;

    @PostMapping
    public ResponseEntity<EmployerResponse> creat(@RequestBody EmployerRequest employerRequest) {
        return ResponseEntity.ok(employerService.create(employerRequest));
    }

    @GetMapping("/{id}")
    public ResponseEntity<EmployerResponse> getById(@PathVariable Long id) {
        return ResponseEntity.ok(employerService.getById(id));
    }

    @GetMapping
    public ResponseEntity<EmployerResponse> getAll() {
        return ResponseEntity.ok((EmployerResponse) employerService.getAll());
    }

    @PutMapping("/{id}")
    public ResponseEntity<EmployerResponse> update(@PathVariable Long id, @RequestBody EmployerRequest employerRequest) {
        return ResponseEntity.ok(employerService.update(id, employerRequest));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        employerService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
