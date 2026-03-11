package com.jsp.esop.Esop.repository;

import com.jsp.esop.Esop.entity.GrantEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigInteger;
import java.util.Date;
import java.util.List;


@Repository
public interface GrantRepository extends JpaRepository<GrantEntity, BigInteger> {

    @Query(value = "from GrantEntity where planId =:planId ")
    List<GrantEntity> getGrantsByPlanId(BigInteger planId);

    @Query(value = "from GrantEntity where planId =:planId and grantStatus =:gs and allocationStatus =:as")
    List<GrantEntity> getGrantByPlanIdAndGrantStatusAndAllocationStatus(@Param("planId") BigInteger planId, @Param("gs") String grantStatus, @Param("as") String AllocationStatus);

    @Transactional
    @Modifying
    @Query(value = "update GrantEntity set grantStatus =:gs , grantDate =:gd where altKey in:grantIds" )
     int updateStatusAndDateById(@Param("grantIds") List<BigInteger> grantIds, @Param("gs") String grantStatus, @Param("gd") Date grantDate);
    //GrantEntity findByEmpId(BigInteger id);

    @Transactional
    @Modifying
    @Query(value = "update GrantEntity set isAccepted =:av , grantDate =:gd where altKey in:grantIds")
    int updateAcceptedById(@Param("grantIds") List<BigInteger> grantIds, @Param("av") String acceptedValue, @Param("gd") Date grantDate);


    @Query(value = "from GrantEntity where planId =:planId and grantStatus='APPROVED' and allocationStatus ='PENDING' and isAccepted ='YES' ")
    List<GrantEntity> getEligibleGrants(BigInteger planId);
}
