package com.example.Banking_App.Servies;

import java.util.UUID;

public class NumberGenrate {
    public static Long genretedAccountNo() {
        UUID uuid = UUID.randomUUID();
        String string = uuid.toString().replaceAll("-", "");
        long value = (Math.abs(string.hashCode()));
        while (String.valueOf(value).length()<10){
            value*=10;
        }
        return Long.parseLong(String.valueOf(value).substring(0,10));
    }
}
