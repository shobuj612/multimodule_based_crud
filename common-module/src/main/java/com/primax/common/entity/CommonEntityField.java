package com.primax.common.entity;

import javax.persistence.Column;
import javax.persistence.MappedSuperclass;

@MappedSuperclass
public class CommonEntityField  extends BaseEntity{
private  static final long serialVersionUID=1L;
@Column(name = "CODE",nullable = false,length = 10,unique = true)
    private String code;

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }
}
