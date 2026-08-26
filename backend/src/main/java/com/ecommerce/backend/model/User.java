package com.ecommerce.backend.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;

import java.time.Instant;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "user")
public class User implements UserDetails {
@Id
private String id;

    @NotBlank(message = "First name is required")
    @Size(max =50 , message = "first name must not exceed 50 characters")
    private String firstName;

    @NotBlank(message = "last name is required")
    @Size(max =50 , message = "last name must not exceed 50 characters")
    private String lastName;

    @NotBlank(message = "email is required")
    @Email(message = "Invalid email address")
    @Indexed(unique = true)
    private String email;

    @NotBlank(message ="Password is required")
    private String password;

    private String phoneNumber;
    private String profileImage;

    @Builder.Default
    private Set<Role> roles = new HashSet<>();

    @Builder.Default
    private boolean enabled = true;

    @Builder.Default
    private boolean emailVerified = false;

    private Instant lastLoginAt;

    @CreatedDate
    private Instant createdAt;

    @LastModifiedDate
    private Instant lastModifiedAt;

     @Override
    public Set<? extends GrantedAuthority> getAuthorities() {
        return roles.stream()
                .map(role -> new SimpleGrantedAuthority("ROLE_" + role.name()))
              .collect(Collectors.toSet());
}
@Override
public String getUsername(){
    return email;
}
@Override
public boolean isEnabled(){
    return enabled;
}
@Override
public boolean isAccountNonExpired(){
    return true;
}
@Override
public boolean isAccountNonLocked(){
    return true;
}
@Override
public boolean isCredentialsNonExpired(){
    return true;
}



}