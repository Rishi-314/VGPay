package com.rishi.vgpay.service;

import java.util.ArrayList;

import org.springframework.stereotype.Service;

@Service
public class AudioMapper {
    public static ArrayList<String> mapToAudioFiles(ArrayList<Integer> list){
        ArrayList<String> audiolist = new ArrayList<>();
        for(int i = 0; i < list.size(); i++){
            if(list.get(i) <= 99){
                audiolist.add("audio/numbers/" + list.get(i) + ".mp3");
            }
            else if(list.get(i) < 1000){
                audiolist.add("audio/hundreds/"+ list.get(i) + ".mp3");
            }
            else{
                audiolist.add("audio/thousands/" + list.get(i) + ".mp3");
            }
        }
        audiolist.add(0, "audio/phrases/payment.mp3");
        audiolist.add("audio/phrases/rupees.mp3");
        audiolist.add("audio/phrases/thanks.mp3");
        return audiolist;
    }
}