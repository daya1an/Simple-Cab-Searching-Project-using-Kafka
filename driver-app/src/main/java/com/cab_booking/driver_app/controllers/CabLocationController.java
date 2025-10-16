package com.cab_booking.driver_app.controllers;

import ch.qos.logback.core.net.SyslogOutputStream;
import com.cab_booking.driver_app.service.CabLocationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
@RequestMapping("/location")
public class CabLocationController {

    @Autowired
    private CabLocationService cabLocationService;

    @PutMapping
    public ResponseEntity updateLocation() throws Exception {

        int range = 100;
        while(range > 0){
            cabLocationService.updateLocation("Current Location : "+Math.random()+","+Math.random());
            Thread.sleep(1000);
            range--;
        }
        cabLocationService.updateLocation("Reached Customer Location!!!");
        return new ResponseEntity<>(Map.of("message", "Location updated successfully"), HttpStatus.OK);
    }
}

