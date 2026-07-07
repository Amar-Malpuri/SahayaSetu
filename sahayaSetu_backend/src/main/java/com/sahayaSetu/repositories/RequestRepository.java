package com.sahayaSetu.repositories;

import com.sahayaSetu.entities.*;
import com.sahayaSetu.entities.enums.RequestStatus;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface RequestRepository extends JpaRepository<Request, Long> {

    
    List<Request> findByNgo(Ngo ngo);


    List<Request> findByStatus(RequestStatus status);


    @Query("""
        SELECT f FROM FundraiserRequest f
        WHERE f.status = :status
    """)
    List<FundraiserRequest> findOpenFundraisers(
            @Param("status") RequestStatus status
    );
}
