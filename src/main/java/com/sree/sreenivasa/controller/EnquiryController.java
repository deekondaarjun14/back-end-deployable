package com.sree.sreenivasa.controller;

import java.util.List;

import org.springframework.web.bind.annotation.*;

import com.sree.sreenivasa.entity.Enquiry;
import com.sree.sreenivasa.service.EnquiryService;

@RestController
@RequestMapping("/api/enquiries")
@CrossOrigin(origins = "http://localhost:5173")
public class EnquiryController {

    private final EnquiryService enquiryService;

    public EnquiryController(EnquiryService enquiryService) {
        this.enquiryService = enquiryService;
    }

    // Save a new enquiry
    @PostMapping
    public Enquiry saveEnquiry(@RequestBody Enquiry enquiry) {
        return enquiryService.saveEnquiry(enquiry);
    }

    // Get all enquiries
    @GetMapping
    public List<Enquiry> getAllEnquiries() {
        return enquiryService.getAllEnquiries();
    }

    // Get enquiry by ID
    @GetMapping("/{id}")
    public Enquiry getEnquiryById(@PathVariable int id) {
        return enquiryService.getEnquiryById(id);
    }

    // Delete enquiry
    @DeleteMapping("/{id}")
    public String deleteEnquiry(@PathVariable int id) {
        enquiryService.deleteEnquiry(id);
        return "Enquiry deleted successfully";
    }
}
