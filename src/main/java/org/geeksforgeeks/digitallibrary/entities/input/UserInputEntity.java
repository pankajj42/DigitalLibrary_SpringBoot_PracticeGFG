package org.geeksforgeeks.digitallibrary.entities.input;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import lombok.Data;

import java.time.Instant;

@Data
public class UserInputEntity {

    private long id;

    @NotBlank(message = "Name is mandatory")
    private String firstName;
    private String lastName;

    @NotNull(message = "Date of Birth is mandatory")
    private Instant dob;

    @NotBlank(message = "Email is mandatory")
    @Email(message = "Email should be valid")
    private String email;

    @NotBlank(message = "Phone Number is mandatory")
    @Pattern(regexp = "\\+?[0-9]{10,15}")
    private String phoneNumber;
}
