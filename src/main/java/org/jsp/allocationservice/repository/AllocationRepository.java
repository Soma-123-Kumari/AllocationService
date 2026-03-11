package org.jsp.allocationservice.repository;

import org.jsp.allocationservice.entity.AllocationEntity;
import org.springframework.data.jpa.repository.JpaRepository;

import java.math.BigInteger;

public interface AllocationRepository extends JpaRepository<AllocationEntity, BigInteger> {

}
