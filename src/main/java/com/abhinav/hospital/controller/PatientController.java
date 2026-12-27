package com.abhinav.hospital.controller;

import com.abhinav.hospital.entity.Patient;
import com.abhinav.hospital.service.PatientService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/patients")
public class PatientController {
    private final PatientService service;
    public PatientController(PatientService service) { this.service = service; }
    @PostMapping @ResponseStatus(HttpStatus.CREATED)
    public Patient create(@Valid @RequestBody Patient patient) { return service.create(patient); }
    @GetMapping public List<Patient> all() { return service.findAll(); }
    @GetMapping("/{id}") public Patient byId(@PathVariable Long id) { return service.findById(id); }
}
