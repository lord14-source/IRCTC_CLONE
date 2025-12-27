package com.IRCTC.demo.utility;

import java.io.Serializable;

public enum Constants implements Serializable {

    SUCCESS_SAVE("Your data is successfully saved"),
    UPDATE_DATA("Your data is updated successfully");

    private final String value;

     Constants(String value){
         this.value=value;
     }
     public String getValue(){
         return value;
     }
}
