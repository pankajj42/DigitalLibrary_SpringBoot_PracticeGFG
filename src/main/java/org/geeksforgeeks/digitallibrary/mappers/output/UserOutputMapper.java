package org.geeksforgeeks.digitallibrary.mappers.output;

import org.geeksforgeeks.digitallibrary.entities.output.UserOutputEntity;
import org.geeksforgeeks.digitallibrary.model.UserModel;
import org.springframework.stereotype.Component;

@Component
public class UserOutputMapper {

    public UserModel mapToModel(UserOutputEntity userOutputEntity) {
        return UserModel.builder()
                .id(userOutputEntity.getId())
                .firstName(userOutputEntity.getFirstName())
                .lastName(userOutputEntity.getLastName())
                .dob(userOutputEntity.getDob())
                .age(userOutputEntity.getAge())
                .email(userOutputEntity.getEmail())
                .phoneNumber(userOutputEntity.getPhoneNumber())
                .createdAt(userOutputEntity.getCreatedAt())
                .updatedAt(userOutputEntity.getUpdatedAt())
                .build();
    }

    public UserOutputEntity mapFromModel( UserModel userModel ) {
        return UserOutputEntity.builder()
                .id(userModel.getId())
                .firstName(userModel.getFirstName())
                .lastName(userModel.getLastName())
                .dob(userModel.getDob())
                .age(userModel.getAge())
                .email(userModel.getEmail())
                .phoneNumber(userModel.getPhoneNumber())
                .createdAt(userModel.getCreatedAt())
                .updatedAt(userModel.getUpdatedAt())
                .build();
    }
}
