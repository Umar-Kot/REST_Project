package dev.kotto.project.RestProject.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;

import java.time.LocalDateTime;
import java.util.HashSet;
import java.util.Set;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotEmpty(message = "Confirmation required")
    @Size(min = 1, max = 20, message = "Invalid request")
    private String name;

    @Column(unique = true)
    @NotEmpty(message = "Confirmation required")
    @Email(message = "Follow the Protocol")
    private String email;

    @Min(value = 12, message = "Request declined. Toddlers restricted.")
    private Integer age;

    @NotEmpty(message = "Confirmation required")
    @Size(min = 6, message = "Invalid request. Password is too short.")
    private String password;

    @CreationTimestamp
    @Column(updatable = false)
    private LocalDateTime createdAt;

    private LocalDateTime deletedAt;


    @Enumerated(EnumType.STRING)
    @Column(nullable = true)
    private UserStatus status =  UserStatus.ACTIVE;

    @PrePersist
    public void prePersist() {
        this.createdAt = LocalDateTime.now();
    }
}
