package com.examly.springapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class AccountStatusLog {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Integer id;
    private String status;

    public AccountStatusLog(){}

    public Integer getId(){
        return id;
    }
    public String getStatus(){
        return status;
    }
    public void setId(Integer id){
        this.id=id;
    }
    public void setStatus(String status){
        this.status=status;

    }
    
}
