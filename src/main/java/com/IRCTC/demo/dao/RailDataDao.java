package com.IRCTC.demo.dao;

import com.IRCTC.demo.entity.Raildata;
import com.IRCTC.demo.external.ExternalObject;
import com.IRCTC.demo.external.ExternalObjectSvc;
import com.IRCTC.demo.repository.RailRepo;
import com.IRCTC.demo.service.RailDataSvc;
import com.IRCTC.demo.utility.Constants;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class RailDataDao implements RailDataSvc {

    private final RailRepo railRepo;
    private final ExternalObjectSvc externalObjectSvc;
    public RailDataDao(RailRepo railRepo,ExternalObjectSvc externalObjectSvc){
        this.railRepo=railRepo;
        this.externalObjectSvc=externalObjectSvc;
    }


    @Override
    public String createRailData(Raildata raildata) {
        railRepo.save(raildata);
        return Constants.SUCCESS_SAVE.getValue();
    }

    @Override
    public Raildata getRailData(String id) {
        System.out.println(railRepo.findById(id).get());
        Raildata raildata=railRepo.findById(id).get();
        ExternalObject externalObject=externalObjectSvc.getData("9f36da57-81a9-44ab-8b59-28de1e4fa3e1");
        System.out.println("this is the data");
        System.out.println(externalObject.getEmail());
        System.out.println();
        return railRepo.findById(id).orElseThrow(()->new RuntimeException("Data is not present"));
    }

    @Override
    public String updateRailData(Raildata raildata) {
        Optional<Raildata>raildata1=railRepo.findById(raildata.getTrain_id());
        raildata1.get().setSeat(raildata.getSeat());

        railRepo.save(raildata);
        return Constants.UPDATE_DATA.getValue();
    }
}
