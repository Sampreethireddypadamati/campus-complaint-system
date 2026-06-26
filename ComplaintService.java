package com.campus.complaints;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    // submit complaint
    public Complaint submitComplaint(Complaint complaint) {
//default status pending
        complaint.setStatus("PENDING");

        return complaintRepository.save(complaint);
    }

    // view all complaints
    public List<Complaint> getAllComplaints() {
        return complaintRepository.findAll();
    }
    
   
    
    
    //update complaints
    public Complaint updateStatus(Long id, String status) {

        Complaint complaint = complaintRepository.findById(id).orElse(null);

        if (complaint != null) {
            complaint.setStatus(status);
            return complaintRepository.save(complaint);
        }

        return null;
    }
    
    //get compl by student only
    public List<Complaint> getComplaintsByStudent(String email) {
        return complaintRepository.findByStudentEmail(email);
    }
    
    
    //delete complaint
    public void deleteComplaint(Long id) {
        complaintRepository.deleteById(id);
    }

}