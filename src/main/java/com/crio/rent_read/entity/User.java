package com.crio.rent_read.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import com.crio.rent_read.enums.Role;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Table(name="users", uniqueConstraints = @UniqueConstraint(columnNames="email"))
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false, unique = true)
    String email;
    @Column(nullable = false) 
    private String password;
    @Column(nullable = false) 
    private String firstName;
    @Column(nullable = false) 
    private String lastName;
    @Enumerated(EnumType.STRING)@Column(nullable = false) @Builder.Default
    private Role role = Role.USER;
    
}
