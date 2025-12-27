package com.IRCTC.demo.controller;

import com.IRCTC.demo.entity.Raildata;
import com.IRCTC.demo.service.RailDataSvc;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("seat")
public class Controllers {

    private final RailDataSvc railDataSvc;
    public Controllers(RailDataSvc railDataSvc){
        this.railDataSvc=railDataSvc;
    }

    @PostMapping
    public ResponseEntity<String>createData(@RequestBody Raildata raildata){
        return ResponseEntity.status(HttpStatus.CREATED).body(railDataSvc.createRailData(raildata));
    }
    @GetMapping("/{id}")
    public ResponseEntity<Raildata> getData(@PathVariable("id")String id){
        return ResponseEntity.status(HttpStatus.OK).body(railDataSvc.getRailData(id));
    }
    @PostMapping("update")
    public ResponseEntity<String> updateData(@RequestBody Raildata raildata){
        return ResponseEntity.status(HttpStatus.OK).body(railDataSvc.updateRailData(raildata));
    }
}
