package com.rishi.vgpay.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RestController;
import com.rishi.vgpay.repository.DeviceRepository;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import java.util.List;
import com.rishi.vgpay.model.Device;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.Optional;
import org.springframework.web.bind.annotation.PutMapping;



@RestController
@RequestMapping
public class DeviceController {   

    @Autowired
    private DeviceRepository devicerepository;

    @GetMapping("/devices")
    public List<Device> getDeviceID() {
        return devicerepository.findAll();
    }

    @PostMapping("/devices")
    public Device createDevice(@RequestBody Device device) {
        return devicerepository.save(device);
    }
    
    @GetMapping("/devices/{id}")
    public Optional<Device> getDeviceID(@PathVariable("id") long id) {
        return devicerepository.findById(id);
        
    }

    @DeleteMapping("/devices/{id}")
    public void deletedevice(@PathVariable("id") long id) {
        devicerepository.deleteById(id);  
    }
    @PutMapping("devices/{id}")
    public Device updatedevice(@PathVariable long id, @RequestBody Device device) {
        device.setDeviceId(id);
        return devicerepository.save(device) ;
    }
}
