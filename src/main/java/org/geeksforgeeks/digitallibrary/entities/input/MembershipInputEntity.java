package org.geeksforgeeks.digitallibrary.entities.input;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

import java.time.Instant;

@Data
public class MembershipInputEntity {

    private long id;

    @NotBlank(message = "User ID is mandatory")
    private long user_id;

    @NotNull(message = "Start Date is mandatory")
    private Instant startDate;

    @NotNull(message = "End Date is mandatory")
    private Instant endDate;
}
