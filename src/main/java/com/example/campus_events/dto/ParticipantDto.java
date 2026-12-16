package com.example.campus_events.dto;

import java.util.List;

public record ParticipantDto(
        String name,
        String email,
        List<RegistrationDto> registrations
) {
}
