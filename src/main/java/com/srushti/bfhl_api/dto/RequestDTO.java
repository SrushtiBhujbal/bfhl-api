package com.srushti.bfhl_api.dto;

import java.util.List;

public class RequestDTO {

    private List<String> data;
    private String largestNumber;
    
private String smallestNumber;

private int alphabetCount;
private int numberCount;
private int specialCharacterCount;


    public List<String> getData() {
        return data;
    }

    public void setData(List<String> data) {
        this.data = data;
    }
}