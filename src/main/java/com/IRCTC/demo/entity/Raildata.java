package com.IRCTC.demo.entity;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "train_seat")
public class Raildata {

    @Id
    @Column(name = "train_id")
    @JsonProperty("train_id")
    private String train_id;

    @Column(name = "seat")
    private String seat;

    // ✅ No-argument constructor (required by JPA)
    public Raildata() {
    }

    // ✅ All-argument constructor
    public Raildata(String train_id, String seat) {
        this.train_id = train_id;
        this.seat = seat;
    }

    // ✅ Getter & Setter for train_id
    public String getTrain_id() {
        return train_id;
    }

    public void setTrain_id(String train_id) {
        this.train_id = train_id;
    }

    // ✅ Getter & Setter for seat
    public String getSeat() {
        return seat;
    }

    public void setSeat(String seat) {
        this.seat = seat;
    }
}
