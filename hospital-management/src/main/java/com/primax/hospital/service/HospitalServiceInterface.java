package com.primax.hospital.service;

import com.primax.hospital.entity.HospitalInformation;

import java.util.List;

public interface HospitalServiceInterface {

    // this is the method to save in the database
    HospitalInformation save(HospitalInformation hospital);

    // this is the method to update in the database
    HospitalInformation update(int id,HospitalInformation hospital);

    // this is the method to get all the list of the hospital
    List<HospitalInformation> getAllList();

    // this is the method to delete from the database
    void deleteInformation(int id);

}
