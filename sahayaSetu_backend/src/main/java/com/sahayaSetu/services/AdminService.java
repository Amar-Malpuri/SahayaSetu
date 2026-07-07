package com.sahayaSetu.services;

import com.sahayaSetu.dtos.NgoResponseDto;
import com.sahayaSetu.dtos.RequestResponseDto;
import com.sahayaSetu.entities.Ngo;
import com.sahayaSetu.entities.enums.NgoStatus;
import com.sahayaSetu.repositories.NgoRepository;
import com.sahayaSetu.repositories.RequestRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class AdminService {

    @Autowired
    private NgoRepository ngoRepository;

    @Autowired
    private RequestRepository requestRepository;

    @Autowired
    private ModelMapper modelMapper;

    public List<NgoResponseDto> getAllNgos() {
        return ngoRepository.findAll().stream()
                .map(ngo -> modelMapper.map(ngo, NgoResponseDto.class))
                .collect(Collectors.toList());
    }

    public List<RequestResponseDto> getAllRequests() {
        return requestRepository.findAll().stream()
                .map(this::mapToDto)
                .collect(Collectors.toList());
    }

    private RequestResponseDto mapToDto(com.sahayaSetu.entities.Request request) {
        if (request instanceof com.sahayaSetu.entities.VolunteerRequest) {
            return modelMapper.map(request, com.sahayaSetu.dtos.VolunteerRequestResponseDto.class);
        } else if (request instanceof com.sahayaSetu.entities.ResourceRequest) {
            return modelMapper.map(request, com.sahayaSetu.dtos.ResourceRequestResponseDto.class);
        } else if (request instanceof com.sahayaSetu.entities.FundraiserRequest) {
            return modelMapper.map(request, com.sahayaSetu.dtos.FundraiserRequestResponseDto.class);
        } else {
            return modelMapper.map(request, RequestResponseDto.class);
        }
    }

    @Transactional
    public void approveNgo(Long ngoId) {
        Ngo ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new RuntimeException("NGO not found"));
        ngo.setStatus(NgoStatus.APPROVED);
        ngo.setApprovedAt(LocalDateTime.now());
        ngoRepository.save(ngo);
    }

    @Transactional
    public void disableNgo(Long ngoId) {
        Ngo ngo = ngoRepository.findById(ngoId)
                .orElseThrow(() -> new RuntimeException("NGO not found"));
        ngo.setStatus(NgoStatus.DISABLED);
        ngoRepository.save(ngo);
    }
}
