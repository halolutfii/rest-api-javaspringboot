package com.thinkconstructive.java_springboot_rest_api.controllers;

import com.thinkconstructive.java_springboot_rest_api.models.CloudVendor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/cloudvendor")
public class CloudVendorAPIService {
    CloudVendor cloudVendor; //Model data

    //    Dummy Data
    //    public CloudVendor getCloudVendorDetails(String Id) {
    //        return new CloudVendor("1", "Test", "Adress", "082110833753");
    //    }

    @GetMapping("{Id}")
    public CloudVendor getCloudVendorDetails(String Id) {
        return cloudVendor;
    }

    // Raw body
     @PostMapping
     public String createCloudVendorData(@RequestBody CloudVendor cloudVendor) {
       this.cloudVendor = cloudVendor;
       return  "CloudVendor created successfully!";
     }

     // body form
    // @PostMapping
    // public String createCloudVendorData(
    //      @RequestParam String id,
    //      @RequestParam String name,
    //      @RequestParam String address,
    //      @RequestParam String phoneNumber)
    //  {
    //      this.cloudVendor = new CloudVendor(id, name, address, phoneNumber);
    //      return "CloudVendor created successfully!";
    //  }

    // Raw body
    @PutMapping
    public String updateCloudVendorData(@RequestBody CloudVendor cloudVendor) {
        this.cloudVendor = cloudVendor;
        return "CloudVendor updated successfully!";
    }

    @DeleteMapping("{Id}")
    public String deleteCloudVendorData(String Id) {
        this.cloudVendor = null;
        return "CloudVendor deleted successfully!";
    }
}
