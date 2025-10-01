package com.primax.common.response;

import java.io.Serializable;


public class CommonResponse implements Serializable {
    private static final long serialVersionUID=1L;
    private boolean status;
    private String message;

    public boolean isStatus() {
        return status;
    }

    public void setStatus(boolean status) {
        this.status = status;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getMessageBn() {
        return messageBn;
    }

    public void setMessageBn(String messageBn) {
        this.messageBn = messageBn;
    }

    public Object getObject() {
        return object;
    }

    public void setObject(Object object) {
        this.object = object;
    }

    private String messageBn;
    // this is the class that is the super class of all the class
    private Object object;

}
