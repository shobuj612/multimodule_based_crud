package com.primax.common.entity;

import javax.persistence.*;
import java.io.Serializable;
import java.util.Date;

@MappedSuperclass
// this is used so that  the child class used this
public class BaseEntity implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    @Column(name = "ID")
    private Integer id;
    @Column(name = "ACTIVE", columnDefinition = "boolean default true")
    private Boolean active = true;
    @Column(name = "ENTRY_USER", nullable = false, updatable = false)
    private Integer entryUser;
    @Column(name = "ENTRY_DATE", nullable = false, updatable = false)
    private Date entryDate;
    @Column(name = "UPDATE_USER", nullable = false, updatable = false)
    private Integer updateUser;
    @Column(name = "UPDATE_DATE", nullable = false, updatable = false)
    private Date updateDate;
    @Column(name = "ENTRY_APP_USER_CODE", insertable = true)
    private String entryAppUserCode;
    @Column(name = "Update_APP_USER_CODE", insertable = true)
    private String updateAppUserCode;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Boolean getActive() {
        return active;
    }

    public void setActive(Boolean active) {
        this.active = active;
    }

    public Integer getEntryUser() {
        return entryUser;
    }

    public void setEntryUser(Integer entryUser) {
        this.entryUser = entryUser;
    }

    public Date getEntryDate() {
        return entryDate;
    }

    public void setEntryDate(Date entryDate) {
        this.entryDate = entryDate;
    }

    public Integer getUpdateUser() {
        return updateUser;
    }

    public void setUpdateUser(Integer updateUser) {
        this.updateUser = updateUser;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    public String getEntryAppUserCode() {
        return entryAppUserCode;
    }

    public void setEntryAppUserCode(String entryAppUserCode) {
        this.entryAppUserCode = entryAppUserCode;
    }

    public String getUpdateAppUserCode() {
        return updateAppUserCode;
    }

    public void setUpdateAppUserCode(String updateAppUserCode) {
        this.updateAppUserCode = updateAppUserCode;
    }
    // this is for the auto inserted the value and update the value

    @PrePersist
    protected  void onCreate(){
        // this onCreate() method is called by the spring data jpa or by the hebernate
        Date now =new Date();
        this.entryDate=now;
        this.updateDate=now;
        // if the user id belongs to the tracking
        if(this.entryUser == null) this.entryUser=1;
        if(this.updateUser == null) this.updateUser=1;

        // this is for the appusercode

        if(this.entryAppUserCode == null) this.entryAppUserCode="system";
        if(this.updateAppUserCode == null) this.updateAppUserCode="system";
    }

    // this is for the update of the code

    @PreUpdate
    protected void  onUpdate(){
        // this onUpdate() method is called by the spring data/jpa
        this.updateDate=new Date();
        this.updateUser=1;
        this.updateAppUserCode="system";
    }

}
