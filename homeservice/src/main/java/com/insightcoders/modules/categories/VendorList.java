package com.insightcoders.modules.categories;


public class VendorList {
    private String imageUrl;
    private String firstname;
    private String lastname;
    private String work;
    private String city;

    public String getImageUrl() {
        System.out.println(imageUrl);
        return imageUrl;
    }
    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
    public String getFirstName() {
        return firstname;
    }
    public void setFirstName(String firstname) {
        this.firstname = firstname;
    }
    public String getLastName() {
        return lastname;
    }
    public void setLastName(String lastname) {
        this.lastname = lastname;
    }
    public String getWork() {
        return work;
    }
    public void setWork(String work) {
        this.work = work;
    }
    public String getCity() {
        return city;
    }
    public void setCity(String city) {
        this.city = city;
    }

    public String toString(){
        return "Vendor [imageUrl= " + imageUrl + ",FirstName= "+ firstname +",LastName= "+ lastname +",Work= "+ work +",City= "+ city +"]";
    }
}