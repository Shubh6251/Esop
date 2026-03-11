package com.jsp.esop.Esop.service;

import com.jsp.esop.Esop.dto.AppResponseDto;
import com.jsp.esop.Esop.dto.GrantDto;
import com.jsp.esop.Esop.entity.GrantEntity;
import com.jsp.esop.Esop.repository.GrantRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.concurrent.ThreadLocalRandom;

@Service
public class GrantServiceImpl implements GrantService{

    @Autowired
    private GrantRepository grantRepository;

    @Override
    public void saveGrant(List<GrantDto> grantDtos) {

        List<GrantEntity> entities = new ArrayList<>();
        for(GrantDto dto: grantDtos){
            GrantEntity entity = new GrantEntity();
            entity.setAltKey(BigInteger.valueOf(ThreadLocalRandom.current().nextLong(5000, 99999)));
            entity.setEmpId(dto.getEmpId());
            entity.setGrantNumber(dto.getGrantNumber());
            entity.setGrantPrice(dto.getGrantPrice());
            entity.setGrantStatus("PENDING");
            entity.setAllocationStatus("PENDING");
            entity.setIsAccepted("No");
            entity.setAcceptedDate(null);
            entity.setFrequency(Long.valueOf(15));
            entity.setPlanId(dto.getPlanId());
            entity.setCreatedDate(new Date());
            entity.setModifiedDate(null);
            entities.add(entity);
        }
        grantRepository.saveAll(entities);
    }

    @Override
    public AppResponseDto findAllGrant() {
        List<GrantEntity> entities = new ArrayList<>();
        try {
            entities = grantRepository.findAll();
            if (!entities.isEmpty()) {
                AppResponseDto response = new AppResponseDto("200", null, "SUCCESS", entities);
                return response;
            }
        } catch (Exception e) {
            return new AppResponseDto("500", e.getMessage(), "FAILURE", null);
        }
        return null;
    }

    @Override
    public AppResponseDto getGrantById(BigInteger grantId) {
        try {
            Optional<GrantEntity> entity = Optional.of(grantRepository.getReferenceById(grantId));
            if (!entity.isEmpty()) {
                return new AppResponseDto("200", null, "SUCCESS", entity);
            }
        }catch (Exception e){
            return new AppResponseDto("500", e.getMessage(), "FAILURE", null);
        }
        return null;
    }

    @Override
    public AppResponseDto getGrantByPlanId(BigInteger planId) {
        try {
            List<GrantEntity> entities = grantRepository.getGrantsByPlanId(planId);
            if (!entities.isEmpty()) {
                return new AppResponseDto("200", null, "SUCCESS", entities);
            }
        } catch (Exception e) {
            return new AppResponseDto("500", e.getMessage(), "FAILURE", null);
        }
        return null;
    }

    @Override
    public AppResponseDto getGrantByPlanIdAndGrantStatusAndAllocationStatus(BigInteger planId, String grantStatus, String allocationStatus) {
        try {
            List<GrantEntity> entities = grantRepository.getGrantByPlanIdAndGrantStatusAndAllocationStatus(planId, grantStatus, allocationStatus);
            if (!entities.isEmpty()) {
                return new AppResponseDto("200", null, "SUCCESS", entities);
            }
        } catch (Exception e) {
            return new AppResponseDto("500", e.getMessage(), "FAILURE", null);
        }
        return null;
    }

    @Override
    public AppResponseDto UpdateGrantStatusAndDateById(List<BigInteger> grantIds) {
//        List<GrantEntity>  entities = grantRepository.updateStatusAndDateById(grantIds, grantStatus, grantDate);
//        grantRepository.saveAll(entities);
        try {
           int updated = grantRepository.updateStatusAndDateById(grantIds, "APPROVED", new Date());
            if(updated==grantIds.size()){

                return new AppResponseDto("200", null, "SUCCESS", grantRepository.findAllById(grantIds));
            }

        }catch (Exception e){
            return new AppResponseDto("500", e.getMessage(), "FAILURE", null);
        }
        return null;
    }

    @Override
    public AppResponseDto updateIsAcceptedGrants(List<BigInteger> grantIds) {
        try{
            int updated = grantRepository.updateAcceptedById(grantIds, "YES", new Date());
            return new AppResponseDto("200", null, "SUCCESS", grantRepository.findAllById(grantIds));
        } catch (Exception e) {
            AppResponseDto failure = new AppResponseDto("500", e.getMessage(), "FAILURE", null);
            return failure;
        }
    }

    @Override
    public AppResponseDto processEligibleGrants(BigInteger planId) {
        try {
            List<GrantEntity> entities = grantRepository.getEligibleGrants(planId);
            return new AppResponseDto("200", null, "SUCCESS", entities);
        }catch (Exception e){
            return new AppResponseDto("500", e.getMessage(), "FAILURE", null);
        }
    }


}
