package com.rishi.vgpay.model;

import java.util.List;

public class PaymentResponse {
    private int amount;
    private List<String> audiofiles;

    public PaymentResponse(int amount, List<String> audiofiles){
        this.amount = amount;
        this.audiofiles = audiofiles; 
    }

    public int getAmount(){
        return amount;
    }
    public List<String> getAudioFiles(){
        return audiofiles;
    }
}
