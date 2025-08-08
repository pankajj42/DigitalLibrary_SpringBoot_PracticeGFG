package org.geeksforgeeks.digitallibrary.mappers.output;

import org.geeksforgeeks.digitallibrary.entities.output.MembershipOutputEntity;
import org.geeksforgeeks.digitallibrary.model.MembershipModel;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
public class MembershipOutputMapper {

    private final UserOutputMapper userOutputMapper;

    @Autowired
    public MembershipOutputMapper(UserOutputMapper userOutputMapper) {
        this.userOutputMapper = userOutputMapper;
    }

    public MembershipModel mapToModel(MembershipOutputEntity outputEntity) {
        return MembershipModel.builder()
                .id(outputEntity.getId())
                .user(userOutputMapper.mapToModel(outputEntity.getUser()))
                .startDate(outputEntity.getStartDate())
                .endDate(outputEntity.getEndDate())
                .status(outputEntity.getStatus())
                .build();
    }

    public MembershipOutputEntity mapFromModel(MembershipModel membershipModel) {
        return MembershipOutputEntity.builder()
                .id(membershipModel.getId())
                .user(userOutputMapper.mapFromModel(membershipModel.getUser()))
                .startDate(membershipModel.getStartDate())
                .endDate(membershipModel.getEndDate())
                .status(membershipModel.getStatus())
                .build();
    }
}
