package com.primax.hospital.repository;

import com.primax.hospital.entity.HospitalInformation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HospitalRepository extends JpaRepository<HospitalInformation,Integer> {
}
