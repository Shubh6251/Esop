package com.jsp.esop.Esop.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.math.BigInteger;
@Data
@AllArgsConstructor
public class GrantDto {
    private BigInteger empId;
    private Long grantNumber;
    private Double grantPrice;
    private Long frequency;
    private BigInteger planId;

    public BigInteger getEmpId() {
        return empId;
    }

    public void setEmpId(BigInteger empId) {
        this.empId = empId;
    }

    public Long getFrequency() {
        return frequency;
    }

    public void setFrequency(Long frequency) {
        this.frequency = frequency;
    }

    public Long getGrantNumber() {
        return grantNumber;
    }

    public void setGrantNumber(Long grantNumber) {
        this.grantNumber = grantNumber;
    }

    public Double getGrantPrice() {
        return grantPrice;
    }

    public void setGrantPrice(Double grantPrice) {
        this.grantPrice = grantPrice;
    }

    public BigInteger getPlanId() {
        return planId;
    }

    public void setPlanId(BigInteger planId) {
        this.planId = planId;
    }
}
