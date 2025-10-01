package com.primax.hotel.entity;

import javax.persistence.*;

import com.primax.common.entity.BaseEntity;
//import com.primax.hospital.entity.HospitalInformation;

//import  lombok.Data;

import java.util.Date;

//@Data
@Entity
@Table(name = "HOTEL_INFORMATION")
public class HotelInformation extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private Integer hotelId;
    private String hotelName;
    private String hotelOwner;
    private Date hotelEstablishedDate;
    private String hotelLocation;
    private Date hotelOpenAt;
    private Date hotelClosedAt;
    // this is foreign key
    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "hospital_id", referencedColumnName = "id")
    // this "id" come from the hospital table
    // hospital_id is the field name in the hotelInformation table
    // hospital_id is the foreign key in this table
    // cascade = CascadeType.ALL ,this means that any change in the hospitalInformation table will change in the hoteltable
    //  this referencedColumnName = "id"  indicates the id colum in the hospitalInformation table

    //private HospitalInformation hospitalInformation;

   // public HospitalInformation getHospitalInformation() {
      //  return hospitalInformation;
   // }

    public Integer getHotelId() {
        return hotelId;
    }

    public void setHotelId(Integer hotelId) {
        this.hotelId = hotelId;
    }

   // public void setHospitalInformation(HospitalInformation hospitalInformation) {
       // this.hospitalInformation = hospitalInformation;
   // }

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

    public Date getHotelEstablishedDate() {
        return hotelEstablishedDate;
    }

    public void setHotelEstablishedDate(Date hotelEstablishedDate) {
        this.hotelEstablishedDate = hotelEstablishedDate;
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
