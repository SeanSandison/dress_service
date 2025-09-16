package com.group40.dress_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="dresstag")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DressTag {
    @EmbeddedId
    private DressTagId dressTagId;

    @ManyToOne
    @MapsId("dress_id")
    @JoinColumn(name="dress_id")
    private Dress dress;

    @ManyToOne
    @MapsId("tag_id")
    @JoinColumn(name="tag_id")
    private Tag tag;
}
