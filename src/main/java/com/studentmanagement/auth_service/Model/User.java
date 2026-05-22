package com.studentmanagement.auth_service.Model;

import com.studentmanagement.auth_service.Enum.Role;
import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "user")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id; // Keep as String, but change the GenerationType

    @Column(unique = true, nullable = false)
    private String username;

    @Column(nullable = false)
    private String password;

    @Column(unique = true)
    private String email;

    @Enumerated(jakarta.persistence.EnumType.STRING)
    private Role role;

}
