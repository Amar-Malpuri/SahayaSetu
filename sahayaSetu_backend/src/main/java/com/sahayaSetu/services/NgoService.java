package com.sahayaSetu.services;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sahayaSetu.dtos.*;
import com.sahayaSetu.entities.*;
import com.sahayaSetu.entities.enums.NgoStatus;
import com.sahayaSetu.entities.enums.RequestStatus;
import com.sahayaSetu.entities.enums.RequestType;
import com.sahayaSetu.repositories.DonationRepository;
import com.sahayaSetu.repositories.NgoRepository;
import com.sahayaSetu.repositories.RequestRepository;

@Service
public class NgoService {

    @Autowired
    private NgoRepository ngoRepository;

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private DonationRepository donationRepository;

    @Autowired
    private ModelMapper modelMapper;

    /* =========================
       CREATE REQUESTS
       ========================= */

    @Transactional
    public void createResourceRequest(Long ngoId, ResourceRequestDto dto) {
        Ngo ngo = getNgoIfApproved(ngoId);

        ResourceRequest request = modelMapper.map(dto, ResourceRequest.class);
        request.setNgo(ngo);
        request.setRequestType(RequestType.RESOURCE);
        request.setStatus(RequestStatus.OPEN);
        request.setQuantityReceived(0);

        requestRepository.save(request);
    }

    @Transactional
    public void createVolunteerRequest(Long ngoId, VolunteerRequestDto dto) {
        Ngo ngo = getNgoIfApproved(ngoId);

        VolunteerRequest request = modelMapper.map(dto, VolunteerRequest.class);
        request.setNgo(ngo);
        request.setRequestType(RequestType.VOLUNTEER);
        request.setStatus(RequestStatus.OPEN);

        requestRepository.save(request);
    }

    @Transactional
    public void createFundraiserRequest(Long ngoId, FundraiserRequestDto dto) {
        Ngo ngo = getNgoIfApproved(ngoId);

        FundraiserRequest request = modelMapper.map(dto, FundraiserRequest.class);
        request.setNgo(ngo);
        request.setRequestType(RequestType.FUNDRAISER);
        request.setStatus(RequestStatus.OPEN);
        request.setCollectedAmount(null);

        requestRepository.save(request);
    }

    /* =========================
       NGO VIEW OWN REQUESTS
       ========================= */

    public List<RequestResponseDto> getNgoRequests(Long ngoId) {
        Ngo ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new RuntimeException("NGO not found"));

        return requestRepository.findByNgo(ngo)
                .stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private RequestResponseDto mapToDto(Request request) {
        if (request instanceof VolunteerRequest) {
            return modelMapper.map(request, VolunteerRequestResponseDto.class);
        }
        if (request instanceof ResourceRequest) {
            return modelMapper.map(request, ResourceRequestResponseDto.class);
        }
        if (request instanceof FundraiserRequest) {
            return modelMapper.map(request, FundraiserRequestResponseDto.class);
        }
        return modelMapper.map(request, RequestResponseDto.class);
    }

    /* =========================
       🔥 NGO VIEW DONATIONS
       ========================= */

    public List<DonationResponseDto> getNgoDonations(Long ngoId) {

        Ngo ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new RuntimeException("NGO not found"));

        return donationRepository.findDonationsByNgo(ngo)
                .stream()
                .map(d -> new DonationResponseDto(
                        d.getDonor().getFullName(),
                        d.getAmount(),
                        d.getFundraiserRequest().getTitle(),
                        d.getDonatedAt()
                ))
                .collect(Collectors.toList());
    }

    /* =========================
       UPDATE PROFILE
       ========================= */

    @Transactional
    public void updateNgoProfile(Long ngoId, NgoUpdateDto dto) {
        Ngo ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new RuntimeException("NGO not found"));

        modelMapper.map(dto, ngo);
        ngoRepository.save(ngo);
    }

    /* =========================
       INTERNAL VALIDATION
       ========================= */

    private Ngo getNgoIfApproved(Long ngoId) {
        Ngo ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new RuntimeException("NGO not found"));

        if (ngo.getStatus() != NgoStatus.APPROVED) {
            throw new RuntimeException("NGO is not approved");
        }
        return ngo;
    }
}
