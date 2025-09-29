package br.com.cartify.user.entity;

import br.com.cartify.auth.AuthProvider;
import br.com.cartify.user.DTO.UserDTO;
import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "users")
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID userId;
    private String fullName;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private String password;

    @Column(columnDefinition = "TEXT")
    private String address;

    @Column(length = 20)
    private String phoneNumber;
    private boolean isActive = true;

    @Enumerated(EnumType.STRING)
    private AuthProvider provider = AuthProvider.LOCAL;
    @Enumerated(EnumType.STRING)
    private UserRole role;


    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    public User(@Valid UserDTO userDTO) {
        this.fullName = userDTO.fullName();
        this.email = userDTO.email();
        this.password = userDTO.password();
        this.address = userDTO.address();
        this.phoneNumber = userDTO.phoneNumber();
    }

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }

}
