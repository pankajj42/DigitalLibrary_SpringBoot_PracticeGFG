package org.geeksforgeeks.digitallibrary.mappers.input;

import org.geeksforgeeks.digitallibrary.commons.enums.MembershipStatus;
import org.geeksforgeeks.digitallibrary.entities.input.MembershipInputEntity;
import org.geeksforgeeks.digitallibrary.model.MembershipModel;
import org.geeksforgeeks.digitallibrary.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MembershipInputMapper {
    private final UserRepository userRepository;

    @Autowired
    public MembershipInputMapper(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public MembershipModel mapToModel(MembershipInputEntity inputEntity) {
        return MembershipModel.builder()
                .id(inputEntity.getId())
                .user(userRepository.findById(inputEntity.getUser_id()))
                .startDate(inputEntity.getStartDate())
                .endDate(inputEntity.getEndDate())
                .status(MembershipStatus.ACTIVE)
                .build();
    }
}
