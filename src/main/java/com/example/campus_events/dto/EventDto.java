package com.example.campus_events.dto;

import com.example.campus_events.model.enums.EventStatus;

import java.time.LocalDateTime;
import java.util.List;

public record EventDto(
        String title,
        String description,
        String location,
        LocalDateTime startDateTime,
        LocalDateTime endDateTime,
        EventStatus status,
        List<RegistrationDto> registrations
) {
}
