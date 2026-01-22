package com.example.asus.soclean.Common;

/**
 * Created by ASUS on 12/31/2017.
 */

public class Laundry {
    private String Name;
    private String Address;
    private String Image;

    public Laundry(){

    }
    public Laundry(String name, String address, String image){
        Name = name;
        Address = address;
        Image = image;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAddress() {
        return Address;
    }

    public void setAddress(String address) {
        Address = address;
    }

    public String getImage() {
        return Image;
    }

    public void setImage(String image) {
        Image = image;
    }


}
