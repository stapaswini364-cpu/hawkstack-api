package com.hawkstack.api.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(name = "details")
public class Details {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;
    private String countryCode;
    private String phone;
    private String address;
    private String pdfPath;
    private String videoPath;

    private Long userId; // Kis user ka detail hai
}