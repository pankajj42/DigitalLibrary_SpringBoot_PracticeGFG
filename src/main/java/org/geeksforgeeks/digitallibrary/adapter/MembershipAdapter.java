package org.geeksforgeeks.digitallibrary.adapter;

import org.geeksforgeeks.digitallibrary.entities.input.MembershipInputEntity;
import org.geeksforgeeks.digitallibrary.mappers.input.MembershipInputMapper;
import org.geeksforgeeks.digitallibrary.model.MembershipModel;
import org.geeksforgeeks.digitallibrary.service.MembershipService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class MembershipAdapter {

    private final MembershipInputMapper membershipInputMapper;
    private final MembershipService membershipService;

    @Autowired
    public MembershipAdapter(MembershipInputMapper membershipInputMapper,
                             MembershipService membershipService) {
        this.membershipInputMapper = membershipInputMapper;
        this.membershipService = membershipService;
    }

    public MembershipModel save(MembershipInputEntity inputEntity) {
        return this.membershipService.add(
                this.membershipInputMapper.mapToModel(inputEntity)
        );
    }

    public MembershipModel getById(long id ) {
        return this.membershipService.getById(id);
    }

    public List<MembershipModel> getAllByUserId(long userId) {
        return this.membershipService.getAllByUserId(userId);
    }

    public List<MembershipModel> getAll() {
        return this.membershipService.getAll();
    }

    public MembershipModel updateById(long id, MembershipInputEntity newInputEntity ) {
        return this.membershipService.updateById(id,
                this.membershipInputMapper.mapToModel(newInputEntity));
    }

    public MembershipModel deleteById(long id ) {
        return this.membershipService.deleteById(id);
    }

}
