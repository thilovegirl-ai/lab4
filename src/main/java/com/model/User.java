package com.model;

import java.io.Serializable;

public class User implements Serializable {
    private static final long serialVersionUID = 1L;
    
    private int id;
    private String fullname;
    private String email;
    private String gender;
    private String major;
    private Integer age; // Dùng Integer để chấp nhận giá trị null nếu không nhập

    public User() {}

    public User(String fullname, String email, String gender, String major, Integer age) {
        this.fullname = fullname;
        this.email = email;
        this.gender = gender;
        this.major = major;
        this.age = age;
    }

    // Getters và Setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getFullname() { return fullname; }
    public void setFullname(String fullname) { this.fullname = fullname; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getGender() { return gender; }
    public void setGender(String gender) { this.gender = gender; }

    public String getMajor() { return major; }
    public void setMajor(String major) { this.major = major; }

    public Integer getAge() { return age; }
    public void setAge(Integer age) { this.age = age; }
}