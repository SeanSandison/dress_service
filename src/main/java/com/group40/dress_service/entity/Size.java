package com.group40.dress_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="sizes")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Size {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="size_id")
    private Long size_id;

    @Column(name="dress_size")
    private Integer dress_size;
}
