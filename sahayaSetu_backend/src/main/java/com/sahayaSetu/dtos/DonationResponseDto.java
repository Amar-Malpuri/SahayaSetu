package com.sahayaSetu.dtos;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class DonationResponseDto {

    private String donorName;
    private BigDecimal amount;
    private String fundraiserTitle;
    private LocalDateTime donatedAt;
}
