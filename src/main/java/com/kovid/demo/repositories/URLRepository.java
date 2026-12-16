package com.kovid.demo.repositories;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import com.kovid.demo.model.URL;

// JpaRepository provides built-in database operations
public interface URLRepository extends JpaRepository<URL, Long> {
    Optional<URL> findByShortCode(String shortCode);
}