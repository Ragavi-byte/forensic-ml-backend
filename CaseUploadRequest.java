package com.example.crimeanalytics.dto;

public class CaseUploadRequest {

    private String murderId;
    private String title;
    private String crimeType;
    private String description;
    private String location;
    private String weaponType;

    // getters & setters
    public String getMurderId() { return murderId; }
    public void setMurderId(String murderId) { this.murderId = murderId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getCrimeType() { return crimeType; }
    public void setCrimeType(String crimeType) { this.crimeType = crimeType; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public String getWeaponType() { return weaponType; }
    public void setWeaponType(String weaponType) { this.weaponType = weaponType; }
}
