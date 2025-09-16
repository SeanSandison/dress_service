package com.group40.dress_service.repository;

import com.group40.dress_service.entity.Size;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface SizeRepository extends JpaRepository<Size,Long> {
    Optional<Size> findByDressSize(String dressSize);
}
