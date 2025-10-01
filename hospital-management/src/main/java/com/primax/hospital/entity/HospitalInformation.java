package com.primax.hospital.entity;

import com.primax.common.entity.BaseEntity;
//import com.primax.hotel.entity.HotelInformation;

import javax.persistence.*;
import java.util.Date;

//import  lombok.Data;
//@Data
@Entity
@Table(name = "HOSPITAL_INFORMATION")
public class HospitalInformation extends BaseEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "hospital_seq")
    @SequenceGenerator(name = "hospital_seq", sequenceName = "hospital_sequence", allocationSize = 1)
    private Integer id;
    private Integer hospitalId;
    private String hospitalName;
    private String hospitalLocation;
    private Date hospitalOpenedDate;
    private Date hospitalClosedDate;
    private Integer hospitalTotalSeat;


    // this is for the relationship between the two table
   // @OneToOne(mappedBy = "hospitalInformation")
    //private HotelInformation hotelInformation;
    // this is "hospitalInformation" comes from the hotelInformation table .this is field

   // public HotelInformation getHotelInformation() {
      //  return hotelInformation;
   // }

   // public void setHotelInformation(HotelInformation hotelInformation) {
      //  this.hotelInformation = hotelInformation;
   // }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Integer getHospitalId() {
        return hospitalId;
    }

    public void setHospitalId(Integer hospitalId) {
        this.hospitalId = hospitalId;
    }

    public String getHospitalName() {
        return hospitalName;
    }

    public void setHospitalName(String hospitalName) {
        this.hospitalName = hospitalName;
    }

    public String getHospitalLocation() {
        return hospitalLocation;
    }

    public void setHospitalLocation(String hospitalLocation) {
        this.hospitalLocation = hospitalLocation;
    }

    public Date getHospitalOpenedDate() {
        return hospitalOpenedDate;
    }

    public void setHospitalOpenedDate(Date hospitalOpenedDate) {
        this.hospitalOpenedDate = hospitalOpenedDate;
    }

    public Date getHospitalClosedDate() {
        return hospitalClosedDate;
    }

    public void setHospitalClosedDate(Date hospitalClosedDate) {
        this.hospitalClosedDate = hospitalClosedDate;
    }

    public Integer getHospitalTotalSeat() {
        return hospitalTotalSeat;
    }

    public void setHospitalTotalSeat(Integer hospitalTotalSeat) {
        this.hospitalTotalSeat = hospitalTotalSeat;
    }

}
