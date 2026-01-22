package com.example.asus.soclean;

/**
 * Created by ASUS on 12/22/2017.
 */

public class User {
    private String Phone;
    private String Name;
    private String Address;
    private String Password;



    public User() {

    }

    public User(String phone,String password,String address,String name) {
        Phone = phone;
        Name = name;
        Address = address;
        Password = password;
    }


    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getPassword() {
        return Password;
    }

    public void setPassword(String password) {
        Password = password;
    }


    public String getPhone() {
        return Phone;
    }

    public void setPhone(String phone) {

    }
}
