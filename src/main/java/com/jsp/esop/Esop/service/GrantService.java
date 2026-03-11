package com.jsp.esop.Esop.service;

import com.jsp.esop.Esop.dto.AppResponseDto;
import com.jsp.esop.Esop.dto.GrantDto;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.List;


public interface GrantService {

    public void saveGrant(List<GrantDto> grantDtos);

    AppResponseDto findAllGrant();

    AppResponseDto getGrantById(BigInteger grantId);

    AppResponseDto getGrantByPlanId(BigInteger planId);

    AppResponseDto getGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId, String grantStatus, String allocationStatus);

    AppResponseDto UpdateGrantStatusAndDateById(List<BigInteger> grantIds);

    AppResponseDto updateIsAcceptedGrants(List<BigInteger> grantIds);

    AppResponseDto processEligibleGrants(BigInteger planId);
}
