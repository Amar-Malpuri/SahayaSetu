package com.sahayaSetu.controllers;

import com.sahayaSetu.dtos.*;
import com.sahayaSetu.services.DonorService;

import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/donor")
public class DonorController {

    @Autowired
    private DonorService donorService;

    /* =====================================================
       🔥 GET OPEN FUNDRAISERS (FIXED API)
       ===================================================== */
    @GetMapping("/fundraisers")
    public ResponseEntity<List<FundraiserRequestResponseDto>> getOpenFundraisers() {
        return ResponseEntity.ok(donorService.getOpenFundraisers());
    }

    /* =====================================================
       DONATE TO FUNDRAISER
       ===================================================== */
    @PostMapping("/requests/{requestId}/donate")
    public ResponseEntity<String> donate(
            @PathVariable Long requestId,
            @RequestParam Long donorId,
            @Valid @RequestBody DonationDto dto) {

        donorService.donateToFundraiser(donorId, requestId, dto);
        return ResponseEntity.ok("Donation processed successfully");
    }

    /* =====================================================
       APPLY FOR VOLUNTEER
       ===================================================== */
    @PostMapping("/requests/{requestId}/volunteer")
    public ResponseEntity<String> volunteer(
            @PathVariable Long requestId,
            @RequestParam Long donorId) {

        donorService.applyForVolunteer(donorId, requestId);
        return ResponseEntity.ok("Volunteer application submitted");
    }

    /* =====================================================
       FULFILL RESOURCE REQUEST
       ===================================================== */
    @PostMapping("/requests/{requestId}/fulfill-resource")
    public ResponseEntity<String> fulfillResource(
            @PathVariable Long requestId,
            @RequestParam Long donorId,
            @Valid @RequestBody ResourceFulfillmentDto dto) {

        donorService.fulfillResourceRequest(donorId, requestId, dto.getQuantity());
        return ResponseEntity.ok("Resource contribution recorded");
    }
}
