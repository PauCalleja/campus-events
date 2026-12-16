package com.example.campus_events.dto;

import com.example.campus_events.model.enums.RegistrationStatus;

import java.time.LocalDate;

public record RegistrationDto(
        LocalDate registrationDate,
        RegistrationStatus status,
        EventDto event,
        ParticipantDto participant
) {
}
