package org.geeksforgeeks.digitallibrary.model;

import lombok.Builder;
import lombok.Data;
import lombok.With;
import org.geeksforgeeks.digitallibrary.commons.enums.MembershipStatus;

import java.time.Instant;

@Data
@Builder
@With
public class MembershipModel {

    private long id;
    private UserModel user;
    private Instant startDate;
    private Instant endDate;
    private MembershipStatus status;
}
