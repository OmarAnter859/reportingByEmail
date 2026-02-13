package org.skyoption.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "email_opens")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailOpen {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String emailId;

    @Column(nullable = false)
    private LocalDateTime openedAt;

    @Column(columnDefinition = "TEXT")
    private String userAgent;
}
