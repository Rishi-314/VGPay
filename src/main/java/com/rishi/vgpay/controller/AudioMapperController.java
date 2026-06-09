package com.rishi.vgpay.controller;

import java.util.ArrayList;
import java.util.List;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.rishi.vgpay.service.AmountParser;
import com.rishi.vgpay.service.AudioMapper;
import com.rishi.vgpay.model.PaymentResponse;

@RestController
public class AudioMapperController {
    @GetMapping("/map")
    public PaymentResponse map(@RequestParam int amount) {
        ArrayList<Integer> list1 = new ArrayList<>();
        list1 = AmountParser.parseAmount(amount);
        ArrayList<String> list = new ArrayList<>();
        list = AudioMapper.mapToAudioFiles(list1);
        return new PaymentResponse(amount, list);
    }
}
