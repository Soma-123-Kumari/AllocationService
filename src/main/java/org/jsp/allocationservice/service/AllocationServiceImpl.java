package org.jsp.allocationservice.service;


import org.jsp.allocationservice.dto.AppResponseDTO;
import org.jsp.allocationservice.entity.AllocationEntity;
import org.jsp.allocationservice.repository.AllocationRepository;
import org.springframework.beans.factory.annotation.Autowired;

import java.math.BigInteger;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class AllocationServiceImpl implements AllocationService {
    @Autowired
    AllocationRepository allocationRepositroy;

    @Override
    public AppResponseDTO processAllocation(List<Map<String, Object>> allocationList) {
        try {
/*
        List<AllocationEntity> entityList  = new ArrayList<>();
        for (Map<String, Object> allocation : allocationList) {
            Integer frequency = (Integer) allocation.get("frequency");
            Double grantNumbers = (Double) allocation.get("grantNumbers");
            Double allocationNumbers = grantNumbers / frequency;
            for (int i = 0; i < frequency; i++) {
                AllocationEntity entity = new AllocationEntity();
                entity.setStatus("PENDING");
                entityList.add(entity);
            }
        }
        allocationRepositroy.saveAll(entityList);

 */
            List<AllocationEntity> entityList = new ArrayList<>();
            entityList = allocationList.stream()
                    .flatMap(map -> {
                        Integer frequency =
                                map.get("frequency") != null ? (Integer) map.get("frequency") : 5;
                        LocalDate date = (LocalDate) map.get("grantDate");
                        return IntStream.range(0, frequency)
                                .mapToObj(i -> {
                                    AllocationEntity entity = new AllocationEntity();
                                    entity.setStatus("PENDING");
                                    LocalDate nextDate = date.plusDays(i + 1);
                                    entity.getPlannedAllocationDate(new Date);
                                    entity.setAllocationYear(new Date().getYear());
                                    entity.setPlannedAllocationDate(null);
                                    entity.setCreatedDate(new Date());
                                    return entity;
                                });
                    }).collect(Collectors.toList());
            allocationRepositroy.saveAll(entityList);
            return new AppResponseDTO("200", null, "SUCCESS", entityList);
        } catch (Exception e) {
            return new AppResponseDTO("500", e.getMessage(), "FAILURE", null);
        }
    }

    @Override
    public  AppResponseDTO preparedAllocation(List<Map<String, Object>> grantMapList) {
        return null;
    }
}