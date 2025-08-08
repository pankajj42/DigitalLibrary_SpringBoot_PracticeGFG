package org.geeksforgeeks.digitallibrary.mappers.input;

import org.geeksforgeeks.digitallibrary.entities.input.UserInputEntity;
import org.geeksforgeeks.digitallibrary.model.UserModel;
import org.springframework.stereotype.Component;

import java.time.Instant;

@Component
public class UserInputMapper {

    public UserModel mapToModel(UserInputEntity inputEntity) {
        Instant now = Instant.now();
        UserModel model =  UserModel.builder()
                .id(inputEntity.getId())
                .firstName(inputEntity.getFirstName())
                .lastName(inputEntity.getLastName())
                .dob(inputEntity.getDob())
                .email(inputEntity.getEmail())
                .phoneNumber(inputEntity.getPhoneNumber())
                .createdAt(now)
                .updatedAt(now)
                .build();
        model.calcAge();
        return model;
    }
}
