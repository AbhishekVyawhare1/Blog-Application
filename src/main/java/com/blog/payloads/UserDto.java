package com.blog.payloads;

import com.blog.entities.Role;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Size;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.HashSet;
import java.util.Set;

@Data
@NoArgsConstructor
public class UserDto {

    private Integer id;

    @NotEmpty
    @Size(min = 4, message = "username must be 4 characters")
    private String name;

    @Email(message = "Email Address is not valid")
    private String email;

    @NotEmpty
    @Size(min = 3,max = 10,message = "password must be min of 3 and max of 10 chars")
    private String password;

    @NotEmpty
    private String about;

    private Set<RoleDTO> roles = new HashSet<>();
}
