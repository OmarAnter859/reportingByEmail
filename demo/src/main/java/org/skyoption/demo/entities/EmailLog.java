package org.skyoption.demo.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "email_logs")
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class EmailLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String emailId;

    @Column(nullable = false)
    private String recipientEmail;

    private Long accountNumber;

    @Column(length = 500)
    private String subject;

    @Column(nullable = false)
    private String emailType;  // DAILY, MONTHLY

    @Column(nullable = false)
    private LocalDateTime sentAt;

    @Column(nullable = false)
    @Builder.Default
    private String status = "SENT";  // SENT, OPENED, FAILED

    @Column
    private LocalDateTime openedAt;

    @Column
    private Integer openCount = 0;

    @Column
    private String userAgent;
}