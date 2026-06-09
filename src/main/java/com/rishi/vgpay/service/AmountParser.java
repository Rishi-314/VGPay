package com.rishi.vgpay.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

@Service
public class AmountParser{
    public static ArrayList<Integer> parseAmount(int amount){
        ArrayList<Integer> list = new ArrayList<>();
        int thousands = (amount / 1000)*1000;
        int hundreds = (amount % 1000 / 100)*100;
        int tens = (amount % 100);
        if(thousands != 0){
            list.add(thousands);
        }
        if(hundreds != 0){
            list.add(hundreds);
        }
        if(tens != 0){
            list.add(tens);
        }
        return list;
    }
}
