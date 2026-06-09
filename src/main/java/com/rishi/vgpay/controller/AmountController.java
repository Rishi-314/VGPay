package com.rishi.vgpay.controller;

import org.springframework.web.bind.annotation.RestController;

import com.rishi.vgpay.service.AmountParser;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.ArrayList;
import java.util.List;

@RestController
public class AmountController {
    @GetMapping("/parse")
    public List<Integer> parse(@RequestParam int amount) {
        List<Integer> list = new ArrayList<>();
        list = (AmountParser.parseAmount(amount));
        return list;
    }
    
}
