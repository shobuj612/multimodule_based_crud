package com.primax.hotel.controller;

import com.primax.hotel.entity.HotelInformation;
import com.primax.hotel.service.HotelService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import static com.primax.common.constants.ApiConstants.PRIVATE_HOTEL_MANAGEMENT_END_POINT;

@RestController
@RequestMapping(PRIVATE_HOTEL_MANAGEMENT_END_POINT + "/hotel")
public class HotelController {
    // this is the logger to find some information of the crud
    private static final Logger logger = LoggerFactory.getLogger(HotelController.class);
    private final HotelService hotelService;

    public HotelController(HotelService hotelService) {
        this.hotelService = hotelService;
    }
    // this is the method to post the data in the database

    @PostMapping("/post")
    public ResponseEntity<HotelInformation> savePostDataByController(@RequestBody HotelInformation hos) {
        return ResponseEntity.ok(hotelService.saveHotelInformation(hos));
    }

    // this is the method to get the data from the database
    @GetMapping("get")
    public ResponseEntity<List<HotelInformation>> getAllHotelInformation() {
        List<HotelInformation> list = hotelService.getAllHotelInformation();
        logger.info("show the data that come from the database {}", list);
        if (list.isEmpty()) {
            logger.info("this list is  empty {}", list);
            throw new RuntimeException("this is list empty");

        } else {
            logger.info("this is not empty list {}", list);
            return ResponseEntity.ok(list);
        }
    }

    @PutMapping("/put/{id}")
    public ResponseEntity<HotelInformation> updateHotelInformationByController(@PathVariable Integer id, @RequestBody HotelInformation hotel) {
        try {
            if (hotel == null) {
                logger.info("this is empty object {}", (Object) null);
                return ResponseEntity.badRequest().build();
            }
            if (hotel.getId() != null && id.equals(hotel.getId())) {
                logger.info("show me the passing object {}", hotel);
                return ResponseEntity.ok(hotelService.updateHotelInformation(id, hotel));
            }

        } catch (Exception e) {
            throw new RuntimeException("this is not changeable");

        }
        // why this is need return null
        // we can use any one of the following
       // throw new RuntimeException("this id is mismatch or record not found");
       // return ResponseEntity.notFound().build();
        return ResponseEntity.status(HttpStatus.CONFLICT).build();
    }

    // this is the method to delete data from the database
    @DeleteMapping("/delete/{id}")
    public void deleteHotelByController(@PathVariable Integer id) {
        hotelService.deleteHotelInformation(id);
    }

}
