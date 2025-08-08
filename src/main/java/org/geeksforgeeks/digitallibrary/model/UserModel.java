package org.geeksforgeeks.digitallibrary.model;

import lombok.Builder;
import lombok.Data;
import lombok.With;

import java.time.Instant;
import java.time.LocalDate;
import java.time.Period;
import java.time.ZoneId;

@Data
@Builder
@With
public class UserModel {

    private LocalDate getLocalDate(Instant time ) {
        return time.atZone(ZoneId.systemDefault()).toLocalDate();
    }
    public void calcAge() {
        this.age = Period.between(getLocalDate(this.dob), getLocalDate(Instant.now())).getYears();
    }

    private long id;
    private String firstName;
    private String lastName;
    private Instant dob;
    private int age;
    private String email;
    private String phoneNumber;
    private Instant createdAt;
    private Instant updatedAt;
}
