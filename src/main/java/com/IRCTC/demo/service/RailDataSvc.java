package com.IRCTC.demo.service;

import com.IRCTC.demo.entity.Raildata;

public interface RailDataSvc {
    String createRailData(Raildata raildata);
    Raildata getRailData(String id);
    String updateRailData(Raildata raildata);

}
