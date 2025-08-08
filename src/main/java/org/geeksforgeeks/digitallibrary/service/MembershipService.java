package org.geeksforgeeks.digitallibrary.service;

import org.geeksforgeeks.digitallibrary.commons.Pick;
import org.geeksforgeeks.digitallibrary.model.MembershipModel;
import org.geeksforgeeks.digitallibrary.repository.MembershipRepository;
import org.geeksforgeeks.digitallibrary.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MembershipService {

    private final UserRepository userRepository;
    private final MembershipRepository membershipRepository;

    @Autowired
    public MembershipService(UserRepository userRepository,
                             MembershipRepository membershipRepository) {
        this.userRepository = userRepository;
        this.membershipRepository = membershipRepository;
    }

    public MembershipModel add(MembershipModel membershipModel) {
        return this.membershipRepository.save(membershipModel);
    }

    public MembershipModel getById(long id) {
        return this.membershipRepository.findById(id);
    }

    public List<MembershipModel> getAllByUserId(long userId) {
        this.userRepository.findById(userId);
        return this.membershipRepository.findAllByUserId(userId);
    }

    public List<MembershipModel> getAll() { return this.membershipRepository.findAll(); }

    public MembershipModel updateById(long id, MembershipModel newMembershipModel ) {
        MembershipModel membershipModel = this.membershipRepository.findById(id);
        membershipModel.setUser(Pick.notNull(
                newMembershipModel.getUser(),membershipModel.getUser()));
        membershipModel.setStartDate(Pick.notNull(
                newMembershipModel.getStartDate(), membershipModel.getStartDate()));
        membershipModel.setEndDate(Pick.notNull(
                newMembershipModel.getEndDate(), membershipModel.getEndDate()));
        membershipModel.setStatus(Pick.notNull(
                newMembershipModel.getStatus(), membershipModel.getStatus()));
        return membershipModel;
    }

    public MembershipModel deleteById(long id) {
        MembershipModel membershipModel = this.membershipRepository.findById(id);
        this.membershipRepository.deleteById(id);
        return membershipModel;
    }
}
