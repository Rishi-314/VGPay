package com.rishi.vgpay.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.rishi.vgpay.model.Device;

public interface DeviceRepository extends JpaRepository<Device, Long> {
    
}