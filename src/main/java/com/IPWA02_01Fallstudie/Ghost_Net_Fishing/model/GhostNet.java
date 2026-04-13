package com.IPWA02_01Fallstudie.Ghost_Net_Fishing.model;

import jakarta.persistence.*;

@Entity
public class GhostNet {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;     
		private Double latitude;
    private Double longitude;
    private String size;

    private String reporterName;      
    private String recoveryName;      
    private String recoveryPhone;     

    @Enumerated(EnumType.STRING)
    private GhostNetStatus status;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public Double getLatitude() {
        return latitude;
    }

    public void setLatitude(Double latitude) {
        this.latitude = latitude;
    }

    public Double getLongitude() {
        return longitude;
    }

    public void setLongitude(Double longitude) {
        this.longitude = longitude;
    }

    public String getSize() {
        return size;
    }

    public void setSize(String size) {
        this.size = size;
    }

    public String getReporterName(){
        return reporterName; 
    }

    public void setReporterName(String reporterName){
        this.reporterName = reporterName; 
    } 

    public String getRecoveryName(){
        return recoveryName; 
    }

    public void setRecoveryName(String recoveryName){
        this.recoveryName = recoveryName; 
    }

    public String getRecoveryPhone(){
        return recoveryPhone;
    }

    public void setRecoveryPhone(String recoveryPhone){
        this.recoveryPhone = recoveryPhone;
    }



    public GhostNetStatus getStatus() {
        return status;
    }

    public void setStatus(GhostNetStatus status) {
        this.status = status;
    }


}
