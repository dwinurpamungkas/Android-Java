package com.example.asus.soclean.Model;

/**
 * Created by ASUS on 1/1/2018.
 */

public class Food {
    private String Name;
    private String Tipe;
    private String Address;
    private String Image;
    private String Descrip;
    private String Price;
    private String Min;
    private String MenuID;

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getTipe() {
        return Tipe;
    }

    public void setTipe(String tipe) {
        Tipe = tipe;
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

    public String getDescrip() {
        return Descrip;
    }

    public void setDescrip(String descrip) {
        Descrip = descrip;
    }

    public String getPrice() {
        return Price;
    }

    public void setPrice(String price) {
        Price = price;
    }

    public String getMin() {
        return Min;
    }

    public void setMin(String min) {
        Min = min;
    }

    public String getMenuID() {
        return MenuID;
    }

    public void setMenuID(String menuID) {
        MenuID = menuID;
    }

    public Food(String name, String tipe, String address, String image, String descrip, String price, String min, String menuID) {

        Name = name;
        Tipe = tipe;
        Address = address;
        Image = image;
        Descrip = descrip;
        Price = price;
        Min = min;
        MenuID = menuID;
    }

    public Food(){

    }
}
