package com.primax.hospital.entity;

import javax.persistence.*;
import java.util.Date;
//import  lombok.Data;
//@Data
@Entity
@Table(name = "HOSPITAL_INFORMATION")
public class HospitalInformation {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Integer id;
    private Integer hospitalId;
    private String hospitalName;
    private String hospitalLocation ;
    private Date   hospitalOpenedDate;
    private Date  hospitalClosedDate;
    private Integer hospitalTotalSeat;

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
