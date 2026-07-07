package com.sahayaSetu.dtos;

import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = true)
public class VolunteerRequestResponseDto extends RequestResponseDto {
    private String skillsRequired;
    private int volunteersRequired;
    // Assuming we might want a 'count' or similar if it exists on entity,
    // but VolunteerRequest entity only had volunteersRequired in earlier view.
    // Wait, checking VolunteerRequest.java in step 58... it had skillsRequired and
    // volunteersRequired.
    // It did NOT have a 'count' of current volunteers in the entity definition I
    // saw.
    // However, the user asked for "VolunteerCount" in DTO inspiration.
    // I will add it but if the entity doesn't support it, I'll have to handle it
    // (maybe 0 for now).
    // Actually, I should check if there is a way to get count.
    // VolunteerParticipation repository count?
    // For now, I'll add the field to DTO.
    private long volunteerCount;
}
