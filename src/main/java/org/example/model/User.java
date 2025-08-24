package org.example.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.LocalDateTime;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
@EntityListeners(AuditingEntityListener.class)
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "Name is required")
    @Size(min = 2, max = 150, message = "Name must be between 2 and 150 characters")
    @Column(nullable = false, length = 150)
    private String name;

    @NotBlank(message = "Email is required")
    @Email(message = "Email should be valid")
    @Size(max = 200, message = "Email must not exceed 200 characters")
    @Column(nullable = false, unique = true, length = 200)
    private String email;

    @NotNull(message = "Age is required")
    @Min(value = 0, message = "Age must be positive")
    @Max(value = 150, message = "Age must be reasonable")
    @Column(nullable = false)
    private Integer age;

    @CreatedDate
    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    public User(String name, String email, Integer age) {
        this.name = name;
        this.email = email;
        this.age = age;
    }

    // Валидация на уровне модели
    @AssertTrue(message = "User data is invalid")
    private boolean isValidUser() {
        return name != null && !name.trim().isEmpty() &&
                email != null && !email.trim().isEmpty() &&
                age != null && age >= 0 && age <= 150;
    }
    // Дополнительная бизнес-логика валидации
    @AssertTrue(message = "Name cannot contain only whitespace")
    private boolean isValidName() {
        return name != null && name.trim().length() >= 2;
    }

    @AssertTrue(message = "Email cannot be empty or contain only whitespace")
    private boolean isValidEmail() {
        return email != null && !email.trim().isEmpty();
    }
}
