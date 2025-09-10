package com.insightcoders.controller;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutionException;

import com.google.protobuf.compiler.PluginProtos;
import com.insightcoders.firebase.DataService;
import com.insightcoders.modules.categories.VendorList;

public class VendorListController {
    private VendorList vendor = new VendorList();
    private DataService dataService = new DataService();

    public List<VendorList> getVendors(String workType) {
        try {
            
            return dataService.getDataList("vendors", workType);

        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }
    
    public List<VendorList> getVendors() {
        try {
            
            return dataService.getDataList("vendors");

        } catch (ExecutionException | InterruptedException e) {
            e.printStackTrace();
        }
        return new ArrayList<>();
    }

    // public boolean addPlayers(VendorList data) {
    // try {
    // DataService.addData("vendors", data.getVendorName(), data);
    // return true;
    // } catch (ExecutionException | InterruptedException e) {
    // e.printStackTrace();
    // }
    // return false;
    // }

    // public List<VendorList> getSearchVendor(String key) {
    // try {
    // return dataService.getSearchVendor(key);

    // } catch (ExecutionException | InterruptedException e) {
    // e.printStackTrace();
    // }
    // return new ArrayList<>();
    // }

    // public List<VendorList> getAllVendorsByCity(String city) {
    // try {
    // return dataService.getDataList("vendor", city);
    // } catch (ExecutionException | InterruptedException e) {
    // e.printStackTrace();
    // }
    // return new ArrayList<>();
    // }
}