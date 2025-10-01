package com.primax.hotel.serviceimpl;

import com.primax.hotel.entity.HotelInformation;

import java.util.List;

public interface HotelServiceInterface {
    // this is the method to post in the database
    // there is no need to use public in the interface method.
    // interface method always be non access modifier
    HotelInformation saveHotelInformation(HotelInformation hotel);
    // this is the method to get the list of hotel from the database
    List<HotelInformation> getAllHotelInformation();
    // this is the method to update in the database
    HotelInformation updateHotelInformation(Integer id,HotelInformation hotelInformation);
    // this is the method to delete row from the database
    void deleteHotelInformation(Integer id);
}
