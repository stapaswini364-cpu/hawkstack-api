package com.hawkstack.api.dto;

import lombok.Data;

@Data
public class DetailsDTO {
    private String name;
    private String email;
    private String countryCode;
    private String phone;
    private String address;
}