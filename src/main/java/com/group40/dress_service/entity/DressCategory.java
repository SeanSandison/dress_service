package com.group40.dress_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="dresscategory")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DressCategory {
    @EmbeddedId
    private DressCategoryId dressCategoryId;

    @ManyToOne
    @MapsId("dress_id")
    @JoinColumn(name="dress_id")
    private Dress dress;

    @ManyToOne
    @MapsId("category_id")
    @JoinColumn(name="category_id")
    private Category category;
}
