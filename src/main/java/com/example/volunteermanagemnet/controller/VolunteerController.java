package com.example.volunteermanagemnet.controller;

import com.example.volunteermanagemnet.dto.VolunteerDto;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import com.example.volunteermanagemnet.service.VolunteerService;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/volunteers")
@RequiredArgsConstructor
public class VolunteerController {
    private final VolunteerService volunteerService;
    @GetMapping
    public ResponseEntity<List<VolunteerDto>> getAllVolunteers()
    {
        return ResponseEntity.ok(volunteerService.findAllVolunteers());
    }
    @GetMapping("/{id}")
    public ResponseEntity<VolunteerDto> getVolunteerById(@PathVariable Long id)
    {
        return ResponseEntity.ok(volunteerService.findVolunteerById(id));
    }
    @GetMapping("/email")
    public ResponseEntity<VolunteerDto> getVolunteerByEmail(
            @RequestParam String email) {

        return ResponseEntity.ok(
                volunteerService.findVolunteerByEmail(email));
    }
    @GetMapping("/city/{city}")
    public ResponseEntity<List<VolunteerDto>> getVolunteerByCity(@PathVariable String  city)
    {
        return ResponseEntity.ok(volunteerService.findVolunteerByCity(city));
    }

    @GetMapping("/availability/{availability}")
    public ResponseEntity<List<VolunteerDto>> getVolunteerByAvailability(
            @PathVariable Boolean availability)
    {
        return ResponseEntity.ok(
                volunteerService.findVolunteerByAvailability(availability));
    }

    @PostMapping
    public ResponseEntity<VolunteerDto> createVolunteer(@Valid @RequestBody VolunteerDto volunteerDto)
    {
        return new ResponseEntity<>(volunteerService.createVolunteer(volunteerDto), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<VolunteerDto> updateVolunteer(@PathVariable Long id, @Valid @RequestBody VolunteerDto volunteerDto)
    {
        return ResponseEntity.ok(volunteerService.updateVolunteer(id,volunteerDto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteVolunteer(@PathVariable Long id)
    {
        volunteerService.deleteVolunteer(id);
        return ResponseEntity.noContent().build();
    }

}
