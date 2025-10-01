package com.primax.hotel.repository;


import com.primax.hotel.entity.HotelInformation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HotelRepository extends JpaRepository<HotelInformation, Integer> {
}
