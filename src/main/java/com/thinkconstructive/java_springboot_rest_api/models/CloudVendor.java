package com.thinkconstructive.java_springboot_rest_api.models;

public class CloudVendor {
    private String Id;
    private String Name;
    private String Adress;
    private String PhoneNumber;

    public CloudVendor() {
    }

    public CloudVendor(String Id, String Name, String Adress, String PhoneNumber) {
        this.Id = Id;
        this.Name = Name;
        this.Adress = Adress;
        this.PhoneNumber = PhoneNumber;
    }

    public String getId() {
        return Id;
    }

    public void setId(String id) {
        Id = id;
    }

    public String getName() {
        return Name;
    }

    public void setName(String name) {
        Name = name;
    }

    public String getAdress() {
        return Adress;
    }

    public void setAdress(String adress) {
        Adress = adress;
    }

    public String getPhoneNumber() {
        return PhoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        PhoneNumber = phoneNumber;
    }
}
