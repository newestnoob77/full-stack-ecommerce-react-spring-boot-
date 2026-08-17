package com.ecommerce.backend.dto;

import java.util.Set;

import com.ecommerce.backend.model.Role;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class UserResponse {
 private String id;
 private String firstName;
 private String lastName;
 private String email;
 private Set<Role> roles;
}
