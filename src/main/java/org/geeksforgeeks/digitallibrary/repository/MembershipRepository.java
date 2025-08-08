package org.geeksforgeeks.digitallibrary.repository;

import org.geeksforgeeks.digitallibrary.entities.output.MembershipOutputEntity;
import org.geeksforgeeks.digitallibrary.exceptions.ResourceNotFoundException;
import org.geeksforgeeks.digitallibrary.mappers.output.MembershipOutputMapper;
import org.geeksforgeeks.digitallibrary.model.MembershipModel;
import org.geeksforgeeks.digitallibrary.repository.jpa.MembershipJPARepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.List;
import java.util.Optional;

@Component
public class MembershipRepository {

    private final MembershipJPARepository membershipJPARepository;
    private final MembershipOutputMapper membershipOutputMapper;

    @Autowired
    public MembershipRepository(MembershipJPARepository membershipJPARepository,
                                MembershipOutputMapper membershipOutputMapper) {
        this.membershipJPARepository = membershipJPARepository;
        this.membershipOutputMapper = membershipOutputMapper;
    }

    public MembershipModel save(MembershipModel membershipModel) {
        MembershipOutputEntity outputEntity
                = this.membershipOutputMapper.mapFromModel(membershipModel);
        MembershipOutputEntity savedOutputEntity
                = this.membershipJPARepository.save(outputEntity);
        return this.membershipOutputMapper.mapToModel(savedOutputEntity);
    }


    public MembershipModel findById(long id) {
        Optional<MembershipOutputEntity> optionalMembershipOutputEntity
                = this.membershipJPARepository.findById(id);
        return optionalMembershipOutputEntity
                .map(this.membershipOutputMapper::mapToModel)
                .orElseThrow(()->new ResourceNotFoundException(MembershipModel.class,"ID",""+id));
    }

    public List<MembershipModel> findAllByUserId( long userId ) {
        return this.membershipJPARepository
                .findAllByUserId(userId)
                .stream()
                .map(this.membershipOutputMapper::mapToModel)
                .toList();
    }

    public List<MembershipModel> findAll() {
        return this.membershipJPARepository
                .findAll()
                .stream()
                .map(this.membershipOutputMapper::mapToModel)
                .toList();
    }

    public void deleteById(long id) {
        this.membershipJPARepository.deleteById(id);
    }
}
