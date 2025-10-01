package com.primax.hospital.controller;
//import  com.primax.common.constants.PRIVATE_HOSPITAL_MANAGEMENT_END_POINT;

//import ch.qos.logback.classic.Logger;
import com.primax.hospital.entity.HospitalInformation;
import com.primax.hospital.service.HospitalService;
//import  lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import static com.primax.common.constants.ApiConstants.PRIVATE_HOSPITAL_MANAGEMENT_END_POINT;

//@AllArgsConstructor
@RestController
@RequestMapping(PRIVATE_HOSPITAL_MANAGEMENT_END_POINT+"/hospital")
public class HospitalController {
    private HospitalService hs;
    private  static final Logger logger =LoggerFactory.getLogger(HospitalController.class);

    public HospitalController(HospitalService hs) {
        this.hs = hs;
    }

    @PostMapping("/post")
    public ResponseEntity<HospitalInformation> postByController(@RequestBody HospitalInformation hos) {
        System.out.println("show the output in the terminal" + hos);
        logger.info("received hospital object in controller {}",hos);
       // Logger logger = null;
        //logger.info("Hospital received in controller: {}", hos);

        try {
            if (hos != null) {
                HospitalInformation saved=hs.save(hos);
                logger.info("saved hospital object in service/DB {}" ,saved);
                return ResponseEntity.ok(saved);
                //return ResponseEntity.ok(hs.save(hos));
            } else {
                logger.warn("hospital object is null");
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
            logger.error("Error while saving hospital in database",e);
            return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
        }

    }

    @GetMapping("/get")
    public ResponseEntity<List<HospitalInformation>> getByController() {
        try {
            List<HospitalInformation> list = hs.getAllList();
            if (list.isEmpty()) {
                return ResponseEntity.noContent().build();
            } else {
                return ResponseEntity.ok(list);
            }
        } catch (Exception e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
    }

    @PutMapping("/put/{id}")
    public ResponseEntity<HospitalInformation> updateByController(
            @PathVariable int id,
            @RequestBody HospitalInformation hos) {
        try {
            if (hos == null) {
                return ResponseEntity.badRequest().build();
            }

            if (hos.getId() != null && id == hos.getId()) {
                HospitalInformation updated = hs.update(id, hos);
                return ResponseEntity.ok(updated);
            } else {
                return ResponseEntity.status(HttpStatus.FORBIDDEN).build();
            }
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }


    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Void> deleteByController(@PathVariable int id) {
        hs.deleteInformation(id);
        return ResponseEntity.noContent().build();
    }


}

