package com.sahayaSetu.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.sahayaSetu.dtos.*;
import com.sahayaSetu.services.NgoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/ngo")
public class NgoController {

    @Autowired
    private NgoService ngoService;

    /* =========================
       CREATE REQUESTS
       ========================= */

    @PostMapping("/requests/resource")
    public ResponseEntity<String> createResourceRequest(
            @Valid @RequestBody ResourceRequestDto dto,
            @RequestParam Long ngoId) {

        ngoService.createResourceRequest(ngoId, dto);
        return ResponseEntity.ok("Resource Request created successfully");
    }

    @PostMapping("/requests/volunteer")
    public ResponseEntity<String> createVolunteerRequest(
            @Valid @RequestBody VolunteerRequestDto dto,
            @RequestParam Long ngoId) {

        ngoService.createVolunteerRequest(ngoId, dto);
        return ResponseEntity.ok("Volunteer Request created successfully");
    }

    @PostMapping("/requests/fundraiser")
    public ResponseEntity<String> createFundraiserRequest(
            @Valid @RequestBody FundraiserRequestDto dto,
            @RequestParam Long ngoId) {

        ngoService.createFundraiserRequest(ngoId, dto);
        return ResponseEntity.ok("Fundraiser Request created successfully");
    }

    /* =========================
       VIEW NGO REQUESTS
       ========================= */

    @GetMapping("/{ngoId}/requests")
    public ResponseEntity<List<RequestResponseDto>> getNgoRequests(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(ngoService.getNgoRequests(ngoId));
    }

    /* =========================
       🔥 VIEW DONATIONS RECEIVED
       ========================= */

    @GetMapping("/{ngoId}/donations")
    public ResponseEntity<List<DonationResponseDto>> getNgoDonations(
            @PathVariable Long ngoId) {

        return ResponseEntity.ok(ngoService.getNgoDonations(ngoId));
    }

    /* =========================
       UPDATE PROFILE
       ========================= */

    @PutMapping("/{ngoId}")
    public ResponseEntity<String> updateProfile(
            @PathVariable Long ngoId,
            @RequestBody NgoUpdateDto dto) {

        ngoService.updateNgoProfile(ngoId, dto);
        return ResponseEntity.ok("Profile updated");
    }
}
