package com.group40.dress_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="categorytag")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class CategoryTag {
    @EmbeddedId
    private CategoryTagId id;

    @ManyToOne
    @MapsId("category_id")
    @JoinColumn(name="category_id")
    private Category category;

    @ManyToOne
    @MapsId("tag_id")
    @JoinColumn(name="tag_id")
    private Tag tag;
}
