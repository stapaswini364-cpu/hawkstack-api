package com.hawkstack.api.repository;

import com.hawkstack.api.entity.Details;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface DetailsRepository extends JpaRepository<Details, Long> {
    boolean existsByEmail(String email);
    List<Details> findByUserId(Long userId);
}