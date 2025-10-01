package com.primax.hotel.service;

import antlr.LexerSharedInputState;
import com.primax.hotel.entity.HotelInformation;
import com.primax.hotel.serviceimpl.HotelServiceInterface;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import com.primax.hotel.repository.HotelRepository;

import java.util.List;

@Service
public class HotelService implements HotelServiceInterface {
    private  static final Logger logger= LoggerFactory.getLogger(HotelService.class);

    private HotelRepository hr;

    public HotelService(HotelRepository hr) {
        this.hr = hr;
    }

    // this is for the post method
    @Override
    public HotelInformation saveHotelInformation(HotelInformation hotel) {
        if (hotel != null){
            logger.info("saved the hotel {}",hotel);
            return hr.save(hotel);
        }
        else {
            throw new RuntimeException("this is object is empty");
        }

    }
    // this is for the getall the datafrom the database
    @Override
    public List<HotelInformation> getAllHotelInformation(){
        List<HotelInformation> list = hr.findAll();
        if (list.isEmpty()){
            logger.info("show the empty list of object in the terminal {}",list);
            throw  new RuntimeException("this list is empty ");
        }
        else {
            return  list;
        }
        // return  hr.findAll();
    }
    @Override
    public HotelInformation updateHotelInformation(Integer id, HotelInformation hot) {
        // lamda variable not use the data type
        //
        if (hot !=null){
            // this method is used to find the method from the database.so that we can update it
            return hr.findById(id).map( exist ->{
                if(hot.getHotelId() !=null){
                    exist.setHotelId(hot.getHotelId());
                }
                if(hot.getHotelName() !=null){
                    exist.setHotelName(hot.getHotelName());
                }
                if(hot.getHotelOwner() !=null){
                    exist.setHotelOwner(hot.getHotelOwner());
                }
                if(hot.getHotelOpenAt()!=null){
                    exist.setHotelOpenAt(hot.getHotelOpenAt());
                }
                if(hot.getHotelClosedAt() !=null){
                    exist.setHotelClosedAt(hot.getHotelClosedAt());
                }
                if(hot.getHotelEstablishedDate() !=null){
                    exist.setHotelEstablishedDate(hot.getHotelEstablishedDate());
                }
                if (hot.getHotelLocation() !=null){
                    exist.setHotelLocation(hot.getHotelLocation());
                }
                logger.info("show the update list {}",exist);
                return hr.save(exist);
            }).orElseThrow(()-> new RuntimeException("this is exist is empty"));

        }
        else {
            throw new RuntimeException("this is not changeable");
        }
    }
//        if (hot != null) {
//            return hr.findById(id).map(existing -> {
//                if (hot.getHotelId() != null) {
//                    existing.setHotelId(hot.getHotelId());
//                }
//                if (hot.getHotelName() != null) {
//                    existing.setHotelName(hot.getHotelName());
//                }
//                if (hot.getHotelOwner() != null) {
//                    existing.setHotelOwner(hot.getHotelOwner());
//                }
//                if (hot.getHotelLocation() != null) {
//                    existing.setHotelLocation(hot.getHotelLocation());
//                }
//                // ইত্যাদি সব field চেক করতে পারেন
//
//                return hr.save(existing);  // ✅ lambda অবশ্যই কিছু return করবে
//            }).orElseThrow(() -> new RuntimeException("Hotel not found with id: " + id));
//        }
//        throw new IllegalArgumentException("Input hotel information cannot be null");
//    }


    // this is for the delete method to delete something from the database
    @Override
    public  void deleteHotelInformation(Integer id){
        hr.deleteById(id);
    }
}
