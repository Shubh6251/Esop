package com.jsp.esop.Esop.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

import java.math.BigInteger;
import java.util.Date;

@Entity
@Table(name = "grant_entity")
public class GrantEntity {
    @Id
    @Column(name = "alt_key")
    private BigInteger altKey;
    @Column(name = "emp_id")
    private BigInteger empId;
    @Column(name = "grant_number")
    private Long grantNumber;
    @Column(name = "grant_price")
    private Double grantPrice;
    @Column(name = "grant_status")
    private String grantStatus;
    @Column(name = "allocation_status")
    private String allocationStatus;
    @Column(name = "is_accepted")
    private String isAccepted;
    @Column(name = "accepted_date")
    private Date acceptedDate;
    @Column(name = "frequency")
    private Long frequency;
    @Column(name = "plan_id")
    private BigInteger planId;
    @Column(name = "created_date")
    private Date createdDate;
    @Column(name = "modified_date")
    private Date modifiedDate;

    public Date getGrantDate() {
        return grantDate;
    }

    public void setGrantDate(Date grantDate) {
        this.grantDate = grantDate;
    }

    @Column(name = "grant_Date")
    private Date grantDate;

    public Date getAcceptedDate() {
        return acceptedDate;
    }

    public void setAcceptedDate(Date acceptedDate) {
        this.acceptedDate = acceptedDate;
    }

    public String getAllocationStatus() {
        return allocationStatus;
    }

    public void setAllocationStatus(String allocationStatus) {
        this.allocationStatus = allocationStatus;
    }

    public BigInteger getAltKey() {
        return altKey;
    }

    public void setAltKey(BigInteger altKey) {
        this.altKey = altKey;
    }

    public Date getCreatedDate() {
        return createdDate;
    }

    public void setCreatedDate(Date createdDate) {
        this.createdDate = createdDate;
    }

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

    public String getGrantStatus() {
        return grantStatus;
    }

    public void setGrantStatus(String grantStatus) {
        this.grantStatus = grantStatus;
    }

    public String getIsAccepted() {
        return isAccepted;
    }

    public void setIsAccepted(String isAccepted) {
        this.isAccepted = isAccepted;
    }

    public Date getModifiedDate() {
        return modifiedDate;
    }

    public void setModifiedDate(Date modifiedDate) {
        this.modifiedDate = modifiedDate;
    }

    public BigInteger getPlanId() {
        return planId;
    }

    public void setPlanId(BigInteger planId) {
        this.planId = planId;
    }
}
