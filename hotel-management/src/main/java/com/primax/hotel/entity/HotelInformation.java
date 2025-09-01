package com.primax.hotel.entity;

import javax.persistence.*;

import  lombok.Data;

import java.util.Date;

@Data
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
    
}
