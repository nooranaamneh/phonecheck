package com.PhoneCheck.demo;

import jakarta.persistence.*;

@Entity
@Table(name = "phone_records")
public class PhoneRecord {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String number;
    private boolean valid;
    private String internationalFormat;
    private String countryName;
    private String carrier;
    private String lineType;
    private String name;
    private String countryCode;

    public PhoneRecord() {}

    public PhoneRecord(String name,PhoneValidationResponse r) {
        this.name = name;
        this.number = r.getNumber();
        this.valid = r.isValid();
        this.internationalFormat = r.getInternational_format();
        this.countryName = r.getCountry_name();
        this.carrier = r.getCarrier();
        this.lineType = r.getLine_type();
        this.countryCode = r.getCountry_code();
    }

    public String getName() { return name; }
    public Long getId() { return id; }
    public String getNumber() { return number; }
    public boolean isValid() { return valid; }
    public String getInternationalFormat() { return internationalFormat; }
    public String getCountryName() { return countryName; }
    public String getCarrier() { return carrier; }
    public String getLineType() { return lineType; }
    public String getCountryCode() { return countryCode; }
}