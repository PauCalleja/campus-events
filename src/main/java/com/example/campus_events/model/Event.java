package com.example.campus_events.model;

import com.example.campus_events.model.enums.EventStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Table(name = "events")
public class Event {

    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name ="title", nullable = false)
    private String title;

    @Column()
    private String description;

    @Column()
    private String location;

    @Column(name ="start_date", nullable = false)
    private LocalDateTime startDateTime;

    @Column(name ="end_date", nullable = false)
    private LocalDateTime endDateTime;

    @Enumerated(EnumType.STRING)
    private EventStatus status;

    @OneToMany(mappedBy = "event")
    private List<Registration> registrations;




}
