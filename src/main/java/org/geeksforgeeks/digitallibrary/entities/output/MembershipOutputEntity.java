package org.geeksforgeeks.digitallibrary.entities.output;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import org.geeksforgeeks.digitallibrary.commons.enums.MembershipStatus;

import java.time.Instant;

@Entity
@Getter
@Builder
@Table(name = "membership")
@NoArgsConstructor
@AllArgsConstructor
public class MembershipOutputEntity {

    @Id
    @GeneratedValue( strategy = GenerationType.IDENTITY)
    @Column(name = "id", nullable = false, unique = true)
    private long id;

    @ManyToOne
    @JoinColumn(name = "user_id", nullable = false)
    private UserOutputEntity user;

    @Column(name = "start_date", nullable = false)
    private Instant startDate;

    @Column(name = "end_date", nullable = false)
    private Instant endDate;

    @Column(name = "membership_status")
    private MembershipStatus status;
}
