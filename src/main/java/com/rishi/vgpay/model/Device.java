package com.rishi.vgpay.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import jakarta.persistence.GenerationType;

@Entity
public class Device {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long deviceId;

    private String merchantName;
    private String companyName;
    private boolean isActive;
    
    public Device(long deviceId, String merchantName, String companyName, boolean isActive){
        this.deviceId = deviceId;
        this.companyName = companyName;
        this.merchantName = merchantName;
        this.isActive = isActive;
    }
    public Device(){

    }

    public long getDeviceID(){
        return deviceId;
    }

    public void setDeviceId(long id){
        this.deviceId = id;
    }
    public String getCompanyName(){
        return companyName;
    }
    public String getMerchantName(){
        return merchantName;
    }
    public boolean getIsActive(){
        return isActive;
    }

}
