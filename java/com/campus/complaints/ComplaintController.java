package com.campus.complaints;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import jakarta.servlet.http.HttpServletRequest;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/complaints")
@CrossOrigin(origins = "http://localhost:5173")
public class ComplaintController {

    @Autowired
    private ComplaintService complaintService;

    // FEATURE: SUBMIT COMPLAINT
    @PostMapping("/submit")
    public Map<String, Object> submit(@RequestBody Complaint complaint,
                                      HttpServletRequest request) {

        String email = (String) request.getAttribute("email");

        if (email == null) {
            throw new RuntimeException("Unauthorized");
        }

        complaint.setEmail(email);

        Complaint saved = complaintService.submitComplaint(complaint);

        Map<String, Object> response = new HashMap<>();
        response.put("message", "Complaint submitted");
        response.put("data", saved);
        System.out.println("EMAIL SAVED: " + complaint.getEmail());
        return response;
    }

    // FEATURE: MY COMPLAINTS + OPTIONAL STATUS FILTER
    @GetMapping("/my")
    public List<Complaint> getMyComplaints(HttpServletRequest request,
                                           @RequestParam(required = false) String status) {

        String email = (String) request.getAttribute("email");

        if (status != null) {
            return complaintService.getComplaintsByStudent(email)
                    .stream()
                    .filter(c -> c.getStatus().equalsIgnoreCase(status))
                    .toList();
        }
        System.out.println("EMAIL FROM TOKEN: " + email);
        return complaintService.getComplaintsByStudent(email);
    }

    // FEATURE: ADMIN VIEW ALL
    @GetMapping("/all")
    public List<Complaint> getAll(HttpServletRequest request) {
        String role = (String) request.getAttribute("role");
        return complaintService.getAllComplaints(role);
    }

    // FEATURE: FILTER BY STATUS
    @GetMapping("/status")
    public List<Complaint> getByStatus(@RequestParam String status) {
        return complaintService.getByStatus(status.toUpperCase());
    }

    // FEATURE: FILTER BY CATEGORY (CASE-INSENSITIVE)
    @GetMapping("/category")
    public List<Complaint> getByCategory(@RequestParam String category) {

        Category cat = Category.fromString(category); // 🔥 new logic added safely

        return complaintService.getByCategory(cat);
    }

    // FEATURE: UPDATE STATUS (ADMIN ONLY + STATUS FLOW)
    @PutMapping("/update/{id}")
    public Complaint update(@PathVariable Long id,
                            @RequestParam String status,
                            HttpServletRequest request) {

        String role = (String) request.getAttribute("role");

        return complaintService.updateStatus(id, status, role);
    }

    // FEATURE: DELETE (ADMIN ONLY)
    @DeleteMapping("/{id}")
    public void delete(@PathVariable Long id,
                       HttpServletRequest request) {

        String role = (String) request.getAttribute("role");

        complaintService.deleteComplaint(id, role);
    }

   // FEATURE: PAGINATION (enable later)
 // FEATURE: PAGINATION
    @GetMapping("/all-paged")
    public Page<Complaint> getAllPaged(@RequestParam int page,
                                      @RequestParam int size,
                                      HttpServletRequest request) {

        String role = (String) request.getAttribute("role");

        Pageable pageable = PageRequest.of(page, size);

        return complaintService.getAllPaged(pageable, role);
    }
    // FEATURE: SEARCH (enable later)
     @GetMapping("/search")
     public List<Complaint> search(@RequestParam String keyword) {
        return complaintService.search(keyword);
    }
}