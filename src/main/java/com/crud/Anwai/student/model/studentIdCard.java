package com.crud.Anwai.student.model;

import java.time.LocalDate;

public class studentIdCard {
    private long Id;
    private String studentname;
    private String studentCode;
    private String depatment;
    private String bloodGroup;
    private String email;
    private String phoneNumber;
    private LocalDate validTill;
    private LocalDate issuedOn;
    private String photoFileName;
    public long getId() {
        return Id;
    }
    public void setId(long id) {
        Id = id;
    }
    public String getStudentname() {
        return studentname;
    }
    public void setStudentname(String studentname) {
        this.studentname = studentname;
    }
    public String getStudentCode() {
        return studentCode;
    }
    public void setStudentCode(String studentCode) {
        this.studentCode = studentCode;
    }
    public String getDepatment() {
        return depatment;
    }
    public void setDepatment(String depatment) {
        this.depatment = depatment;
    }
    public String getBloodGroup() {
        return bloodGroup;
    }
    public void setBloodGroup(String bloodGroup) {
        this.bloodGroup = bloodGroup;
    }
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public String getPhoneNumber() {
        return phoneNumber;
    }
    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
    public LocalDate getValidTill() {
        return validTill;
    }
    public void setValidTill(LocalDate validTill) {
        this.validTill = validTill;
    }
    public LocalDate getIssuedOn() {
        return issuedOn;
    }
    public void setIssuedOn(LocalDate issuedOn) {
        this.issuedOn = issuedOn;
    }
    public String getPhotoFileName() {
        return photoFileName;
    }
    public void setPhotoFileName(String photoFileName) {
        this.photoFileName = photoFileName;
    }

}

