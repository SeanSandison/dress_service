package com.group40.dress_service.repository;

import com.group40.dress_service.entity.Dress;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DressRepository extends JpaRepository<Dress, Long>{
    List<Dress> findByDesigner(String designer);
    List<Dress> findByDressNameContainingIgnoreCase(String keyword);
}
