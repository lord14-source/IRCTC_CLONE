package com.IRCTC.demo.repository;

import com.IRCTC.demo.entity.Raildata;
import org.springframework.data.jpa.repository.JpaRepository;

public interface RailRepo extends JpaRepository<Raildata,String> {
}
