package org.geeksforgeeks.digitallibrary.repository.jpa;

import org.geeksforgeeks.digitallibrary.entities.output.MembershipOutputEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface MembershipJPARepository extends JpaRepository<MembershipOutputEntity, Long> {

    List<MembershipOutputEntity> findAllByUserId(Long userId);
}
