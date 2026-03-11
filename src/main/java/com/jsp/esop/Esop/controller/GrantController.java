package com.jsp.esop.Esop.controller;

import com.jsp.esop.Esop.dto.AppResponseDto;
import com.jsp.esop.Esop.dto.GrantDto;
import com.jsp.esop.Esop.service.GrantService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigInteger;
import java.util.List;

@RestController
public class GrantController {

    @Autowired
    private GrantService grantService;

    @RequestMapping(value = "/saveUsers")
    public void processSaveGrant(@RequestBody List<GrantDto> grantDto) {
        grantService.saveGrant(grantDto);
    }

    @RequestMapping(value = "/getUsers")
    public @ResponseBody AppResponseDto processGetAllGrant() {
        return grantService.findAllGrant();
    }

    @RequestMapping(value = "/getUser/{id}")
    public @ResponseBody AppResponseDto processGetGrantById(@PathVariable("id") BigInteger grantId) {
        return grantService.getGrantById(grantId);
    }

    @RequestMapping(value = "/getUsers/{planId}")
    public @ResponseBody AppResponseDto processGetGrantByPlanId(@PathVariable BigInteger planId) {
        return grantService.getGrantByPlanId(planId);
    }

    @RequestMapping(value = "/getUsers/{planId}/{grantStatus}/{allocationStatus}")
    public @ResponseBody AppResponseDto processGetGrantByPlanIdAndGrantStatusAndAllocationStatus(@PathVariable("planId") BigInteger planId, @PathVariable("grantStatus") String grantStatus, @PathVariable("allocationStatus") String allocationStatus) {
        return grantService.getGrantByPlanIdAndGrantStatusAndAllocationStatus(planId, grantStatus, allocationStatus);
    }

    @RequestMapping(value = "/updateStatusAndDate")
    public @ResponseBody AppResponseDto processUpdateGrantStatusAndDateById(@RequestBody List<BigInteger> grantIds) {
        return grantService.UpdateGrantStatusAndDateById(grantIds);
    }

    @RequestMapping(value = "/updateIsAccepted")
    public @ResponseBody AppResponseDto processUpdateIsAcceptedById(@RequestBody List<BigInteger> grantIds) {
        return grantService.updateIsAcceptedGrants(grantIds);
    }

    @RequestMapping(value = "/getEligibleGrants/{planId}")
    public @ResponseBody AppResponseDto getEligibleGrants(@PathVariable BigInteger planId){
        return grantService.processEligibleGrants(planId);
    }

}
