package com.group40.dress_service.repository;

import com.group40.dress_service.entity.Tag;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface TagRepository extends JpaRepository<Tag, Long>{
    Optional<Tag> findByTagName(String tagName);
}
