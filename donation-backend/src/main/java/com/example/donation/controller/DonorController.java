package com.example.donation.controller;

import com.example.donation.entity.Donor;
import com.example.donation.service.DonorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/donors")
public class DonorController {

    @Autowired
    private DonorService donorService;

    // ✅ Home API (for browser)
    @GetMapping("/")
    public String home() {
        return "Donation Backend Running Successfully 🚀";
    }

    // ✅ GET all donors
    @GetMapping
    public List<Donor> getDonors() {
        return donorService.getAllDonors();
    }

    // ✅ GET donor by ID
    @GetMapping("/{id}")
    public Donor getDonorById(@PathVariable Long id) {
        return donorService.getDonorById(id);
    }

    // ✅ POST new donor
    @PostMapping
    public Donor addDonor(@RequestBody Donor donor) {
        return donorService.saveDonor(donor);
    }

    // ✅ DELETE donor
    @DeleteMapping("/{id}")
    public String deleteDonor(@PathVariable Long id) {
        donorService.deleteDonor(id);
        return "Donor deleted successfully";
    }
}