package com.primax.hospital.service;

import com.primax.hospital.entity.HospitalInformation;
import com.primax.hospital.repository.HospitalRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Service

public class HospitalService  implements HospitalServiceInterface{
    @Autowired private  HospitalRepository hr;
   private static final  Logger logger=LoggerFactory.getLogger(HospitalService.class);

    @Override
    @Transactional
    public HospitalInformation save(HospitalInformation hos){
        System.out.println("Hospital name: " + hos.getHospitalName());
        logger.info("saving hospital + {}",hos);
        return hr.save(hos);
    }
    @Override
    public List<HospitalInformation> getAllList(){
        return  hr.findAll();
    }
    @Override
    public HospitalInformation update(int id,HospitalInformation hos){
        return hr.findById(id).map(existing->{
            // this map is a method in the wrapper in the class.named Optoinal
            if(hos.getHospitalId()!=null){
                existing.setHospitalId(hos.getHospitalId());
            }
            if(hos.getHospitalName()!=null){
                existing.setHospitalName(hos.getHospitalName());
            }
            if(hos.getHospitalLocation()!=null){
                existing.setHospitalLocation(hos.getHospitalLocation());
            }
            if(hos.getHospitalOpenedDate()!=null){
                existing.setHospitalOpenedDate(hos.getHospitalOpenedDate());
            }
            if(hos.getHospitalClosedDate()!=null){
                existing.setHospitalClosedDate(hos.getHospitalClosedDate());
            }
            if(hos.getHospitalTotalSeat()!=null){
                existing.setHospitalTotalSeat(hos.getHospitalTotalSeat());
            }

            return  hr.save(existing);
        }).orElseThrow(()-> new RuntimeException("there is some missing"));
    }
    @Override
    public  void deleteInformation(int id){
        hr.deleteById(id);
    }
}
