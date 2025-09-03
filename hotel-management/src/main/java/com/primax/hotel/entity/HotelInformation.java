package com.primax.hotel.entity;

import javax.persistence.*;

//import  lombok.Data;

import java.util.Date;

//@Data
@Entity
@Table(name = "HOTEL_INFORMATION")
public class HotelInformation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private  String hotelName;
    private  String hotelOwner;
    private Date hotelEstablisdDate;
    private  String hotelLocation;
    private  Date hotelOpenAt;
    private  Date hotelClosedAt;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getHotelName() {
        return hotelName;
    }

    public void setHotelName(String hotelName) {
        this.hotelName = hotelName;
    }

    public String getHotelOwner() {
        return hotelOwner;
    }

    public void setHotelOwner(String hotelOwner) {
        this.hotelOwner = hotelOwner;
    }

    public Date getHotelEstablisdDate() {
        return hotelEstablisdDate;
    }

    public void setHotelEstablisdDate(Date hotelEstablisdDate) {
        this.hotelEstablisdDate = hotelEstablisdDate;
    }

    public String getHotelLocation() {
        return hotelLocation;
    }

    public void setHotelLocation(String hotelLocation) {
        this.hotelLocation = hotelLocation;
    }

    public Date getHotelOpenAt() {
        return hotelOpenAt;
    }

    public void setHotelOpenAt(Date hotelOpenAt) {
        this.hotelOpenAt = hotelOpenAt;
    }

    public Date getHotelClosedAt() {
        return hotelClosedAt;
    }

    public void setHotelClosedAt(Date hotelClosedAt) {
        this.hotelClosedAt = hotelClosedAt;
    }
}
