package com.campus.complaints;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import org.springframework.data.repository.PagingAndSortingRepository;
public interface ComplaintRepository extends JpaRepository<Complaint, Long> {

    List<Complaint> findByEmail(String email);

    List<Complaint> findByStatus(String status);

    List<Complaint> findByCategory(Category category);

    List<Complaint> findByEmailAndStatus(String email, String status);
    
    List<Complaint> findByTitleContainingIgnoreCaseOrDescriptionContainingIgnoreCase(String title, String description);
}