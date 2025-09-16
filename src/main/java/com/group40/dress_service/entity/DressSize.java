package com.group40.dress_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="dresssize")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class DressSize {
    @EmbeddedId
    private DressSizeId dressSizeId;

    @ManyToOne
    @MapsId("dress_id")
    @JoinColumn(name="dress_id")
    private Dress dress;

    @ManyToOne
    @MapsId("size_id")
    @JoinColumn(name="size_id")
    private Size size;
}
