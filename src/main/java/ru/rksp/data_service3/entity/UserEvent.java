package ru.rksp.data_service3.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.OffsetDateTime;

@Entity
@Table(name = "user_event")
@Getter @Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserEvent {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name="event_type", nullable=false)
    private String eventType;

    @Column(name="event_time", nullable=false)
    private OffsetDateTime eventTime;
}