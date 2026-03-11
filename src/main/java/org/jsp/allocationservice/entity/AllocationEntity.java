package org.jsp.allocationservice.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

import java.math.BigInteger;
import java.time.Year;
import java.util.Date;

@Data
@Entity
@Table(name = "allocation_maser")
public class AllocationEntity {

    @Id
    @Column(name = "altKey")
    private BigInteger altKey;

    @Column(name = "grant_Id")
    private BigInteger grantId;

    @Column(name = "Allocation_Numbers")
    private Double AllocationNumbers;

    @Column(name = "planned_Allocation_date")
    private Date plannedAllocationDate;

    @Column(name = "allocation_Year")
    private Year allocationYear;

    @Column(name = "status")
    private String status;

    @Column(name = "created_date")
    private Date createdDate;

    @Column(name = "modified_date")
    private Date modifiedDate;


}