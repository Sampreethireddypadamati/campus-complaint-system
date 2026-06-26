package com.campus.complaints;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ComplaintService {

    @Autowired
    private ComplaintRepository complaintRepository;

    private final List<String> VALID_STATUS = List.of(
            "PENDING",
            "IN_PROGRESS",
            "RESOLVED",
            "REJECTED"
    );

    // FEATURE: SUBMIT COMPLAINT
    public Complaint submitComplaint(Complaint complaint) {

        complaint.setStatus("PENDING");
        complaint.setCreatedAt(LocalDateTime.now());

        // FEATURE: OTHERS VALIDATION
        if (complaint.getCategory() == Category.OTHERS &&
                (complaint.getOtherDescription() == null || complaint.getOtherDescription().isBlank())) {
            throw new RuntimeException("Provide details for OTHERS");
        }

        return complaintRepository.save(complaint);
    }

    // FEATURE: STUDENT VIEW
    public List<Complaint> getComplaintsByStudent(String email) {
        return complaintRepository.findByEmail(email);
    }

    // FEATURE: ADMIN VIEW ALL
    public List<Complaint> getAllComplaints(String role) {
        checkAdmin(role);
        return complaintRepository.findAll();
    }

    // FEATURE: FILTER BY STATUS
    public List<Complaint> getByStatus(String status) {
        return complaintRepository.findByStatus(status);
    }

    // FEATURE: FILTER BY CATEGORY
    public List<Complaint> getByCategory(Category category) {
        return complaintRepository.findByCategory(category);
    }

    // FEATURE: STATUS FLOW (NO SKIPPING)
    public Complaint updateStatus(Long id, String status, String role) {

        checkAdmin(role);

        Complaint complaint = complaintRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Not found"));

        String current = complaint.getStatus();
        String next = status.toUpperCase();

        if (!isValidTransition(current, next)) {
            throw new RuntimeException("Invalid status transition");
        }

        complaint.setStatus(next);
        return complaintRepository.save(complaint);
    }

    // FEATURE: STATUS TRANSITION LOGIC
    private boolean isValidTransition(String current, String next) {

        if (current.equals("PENDING") && next.equals("IN_PROGRESS")) return true;
        if (current.equals("IN_PROGRESS") && (next.equals("RESOLVED") || next.equals("REJECTED"))) return true;

        return false;
    }
//FEATURE: PAGINATION
    public Page<Complaint> getAllPaged(Pageable pageable, String role) {
        if (!"ADMIN".equals(role)) {
            throw new RuntimeException("Only admin allowed");
        }

        return complaintRepository.findAll(pageable);
    }
    
 // FEATURE: SEARCH
    public List<Complaint> search(String keyword) {
        return complaintRepository
                .findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(keyword, keyword);
    }
    
    // FEATURE: DELETE (ADMIN ONLY)
    public void deleteComplaint(Long id, String role) {
        checkAdmin(role);
        complaintRepository.deleteById(id);
    }

    // FEATURE: ROLE CHECK
    private void checkAdmin(String role) {
        if (!"ADMIN".equalsIgnoreCase(role)) {
            throw new RuntimeException("Access denied");
        }
    }
}