package dev.kotto.project.RestProject.dto;

import dev.kotto.project.RestProject.model.User;
import jakarta.persistence.Column;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter @Setter
@Data
public class UserDTO {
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

    public UserDTO(User user) {
        this.name = user.getName();
        this.email = user.getEmail();
        this.age = user.getAge();
    }
}
