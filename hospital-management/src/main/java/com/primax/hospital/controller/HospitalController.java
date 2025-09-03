package com.primax.hospital.controller;
//import  com.primax.common.constants.PRIVATE_HOSPITAL_MANAGEMENT_END_POINT;

import com.primax.hospital.entity.HospitalInformation;
import com.primax.hospital.service.HospitalService;
//import  lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.primax.common.constants.ApiConstants.PRIVATE_HOSPITAL_MANAGEMENT_END_POINT;

//@AllArgsConstructor
@RestController
@RequestMapping(PRIVATE_HOSPITAL_MANAGEMENT_END_POINT+"/hospital")
public class HospitalController {
    private HospitalService hs;

    public HospitalController(HospitalService hs) {
        this.hs = hs;
    }

    @PostMapping("/post")
    public ResponseEntity<HospitalInformation> postByController(@RequestBody HospitalInformation hos) {
        try {
            if (hos != null) {
                return ResponseEntity.ok(hs.save(hos));
            } else {
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }
        } catch (Exception e) {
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

