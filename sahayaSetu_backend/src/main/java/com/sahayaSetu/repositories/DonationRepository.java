package com.sahayaSetu.repositories;

import com.sahayaSetu.entities.Donation;
import com.sahayaSetu.entities.Donor;
import com.sahayaSetu.entities.FundraiserRequest;
import com.sahayaSetu.entities.Ngo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface DonationRepository extends JpaRepository<Donation, Long> {

    List<Donation> findByDonor(Donor donor);

    List<Donation> findByFundraiserRequest(FundraiserRequest request);

    // 🔥 NGO wise donations
    @Query("""
        SELECT d FROM Donation d
        WHERE d.fundraiserRequest.ngo = :ngo
        ORDER BY d.donatedAt DESC
    """)
    List<Donation> findDonationsByNgo(Ngo ngo);
}
