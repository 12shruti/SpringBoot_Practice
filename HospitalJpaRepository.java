package com.hospitalmanagementsystem.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hospitalmanagementsystem.entity.Hospital;

public interface HospitalJpaRepository extends JpaRepository<Hospital, Integer> {

}
