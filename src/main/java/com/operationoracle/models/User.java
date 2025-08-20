package com.operationoracle.models;

import java.sql.Date;
import java.sql.Time;
import java.time.LocalDateTime;


public class User {
    private int id;
    private String username;
    private String passwordHash;
    private Date birthDate;
    private Time birthTime;
    private String baziEightCharacters;

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPasswordHash() {
        return passwordHash;
    }

    public void setPasswordHash(String passwordHash) {
        this.passwordHash = passwordHash;
    }

    public Date getBirthDate() {
        return birthDate;
    }

    public void setBirthDate(Date birthDate) {
        this.birthDate = birthDate;
    }

    public Time getBirthTime() {
        return birthTime;
    }

    public void setBirthTime(Time birthTime) {
        this.birthTime = birthTime;
    }

    public String getBaziEightCharacters() {
        return baziEightCharacters;
    }

    public void setBaziEightCharacters(String bazi) {
        this.baziEightCharacters = bazi;
    }

    public LocalDateTime getDateTimeOfBirth() {
        if (birthDate == null || birthTime == null) {
            return null;
        }
        return LocalDateTime.of(birthDate.toLocalDate(), birthTime.toLocalTime());
    }
}