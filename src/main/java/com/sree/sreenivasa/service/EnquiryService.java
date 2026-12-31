
package com.sree.sreenivasa.service;

import org.springframework.stereotype.Service;
import java.util.List;

import com.sree.sreenivasa.entity.Enquiry;
import com.sree.sreenivasa.repository.EnquiryRepository;

@Service
public class EnquiryService {

    private final EnquiryRepository enquiryRepository;

    public EnquiryService(EnquiryRepository enquiryRepository) {
        this.enquiryRepository = enquiryRepository;
    }

    public Enquiry saveEnquiry(Enquiry enquiry) {
        return enquiryRepository.save(enquiry);
    }

    public List<Enquiry> getAllEnquiries() {
        return enquiryRepository.findAll();
    }

    public Enquiry getEnquiryById(int id) {
        return enquiryRepository.findById(id).orElse(null);
    }

    public void deleteEnquiry(int id) {
        enquiryRepository.deleteById(id);
    }
}
