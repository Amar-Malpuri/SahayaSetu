package com.sahayaSetu.services;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sahayaSetu.dtos.DonationDto;
import com.sahayaSetu.dtos.FundraiserRequestResponseDto;
import com.sahayaSetu.entities.Donation;
import com.sahayaSetu.entities.Donor;
import com.sahayaSetu.entities.FundraiserRequest;
import com.sahayaSetu.entities.ResourceRequest;
import com.sahayaSetu.entities.VolunteerParticipation;
import com.sahayaSetu.entities.VolunteerRequest;
import com.sahayaSetu.entities.enums.RequestStatus;
import com.sahayaSetu.entities.enums.VolunteerParticipationStatus;
import com.sahayaSetu.repositories.DonationRepository;
import com.sahayaSetu.repositories.DonorRepository;
import com.sahayaSetu.repositories.RequestRepository;
import com.sahayaSetu.repositories.VolunteerParticipationRepository;

@Service
public class DonorService {

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private DonorRepository donorRepository;

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private VolunteerParticipationRepository volunteerParticipationRepository;

    @Autowired
    private ModelMapper modelMapper;

    /* =======================
       GET OPEN FUNDRAISERS
       ======================= */
    public List<FundraiserRequestResponseDto> getOpenFundraisers() {
        return requestRepository.findOpenFundraisers(RequestStatus.OPEN)
                .stream()
                .map(f -> modelMapper.map(f, FundraiserRequestResponseDto.class))
                .collect(Collectors.toList());
    }

    /* =======================
       DONATE TO FUNDRAISER
       ======================= */
    @Transactional
    public void donateToFundraiser(Long donorId, Long requestId, DonationDto dto) {

        Donor donor = donorRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        FundraiserRequest fundraiser = requestRepository.findById(requestId)
                .filter(r -> r instanceof FundraiserRequest)
                .map(r -> (FundraiserRequest) r)
                .orElseThrow(() -> new RuntimeException("Fundraiser not found"));

        Donation donation = new Donation();
        donation.setDonor(donor);
        donation.setFundraiserRequest(fundraiser);
        donation.setAmount(dto.getAmount());
        donation.setPaymentMode(dto.getPaymentMode());
        donation.setPaymentReference(dto.getPaymentReference());
        donationRepository.save(donation);

        BigDecimal current = fundraiser.getCollectedAmount() == null
                ? BigDecimal.ZERO
                : fundraiser.getCollectedAmount();

        fundraiser.setCollectedAmount(current.add(dto.getAmount()));

        if (fundraiser.getCollectedAmount()
                .compareTo(fundraiser.getTargetAmount()) >= 0) {
            fundraiser.setStatus(RequestStatus.FULFILLED);
        }

        requestRepository.save(fundraiser);
    }

    /* =======================
       APPLY FOR VOLUNTEER
       ======================= */
    @Transactional
    public void applyForVolunteer(Long donorId, Long requestId) {

        Donor donor = donorRepository.findById(donorId)
                .orElseThrow(() -> new RuntimeException("Donor not found"));

        VolunteerRequest volunteerRequest = requestRepository.findById(requestId)
                .filter(r -> r instanceof VolunteerRequest)
                .map(r -> (VolunteerRequest) r)
                .orElseThrow(() -> new RuntimeException("Volunteer request not found"));

        VolunteerParticipation participation = new VolunteerParticipation();
        participation.setDonor(donor);
        participation.setVolunteerRequest(volunteerRequest);
        participation.setStatus(VolunteerParticipationStatus.APPLIED);

        volunteerParticipationRepository.save(participation);
    }

    /* =======================
       FULFILL RESOURCE
       ======================= */
    @Transactional
    public void fulfillResourceRequest(Long donorId, Long requestId, int quantity) {

        ResourceRequest resourceRequest = requestRepository.findById(requestId)
                .filter(r -> r instanceof ResourceRequest)
                .map(r -> (ResourceRequest) r)
                .orElseThrow(() -> new RuntimeException("Resource request not found"));

        int current = resourceRequest.getQuantityReceived();
        int needed = resourceRequest.getQuantityRequired();

        resourceRequest.setQuantityReceived(current + quantity);

        if (resourceRequest.getQuantityReceived() >= needed) {
            resourceRequest.setStatus(RequestStatus.FULFILLED);
        }

        requestRepository.save(resourceRequest);
    }
}
