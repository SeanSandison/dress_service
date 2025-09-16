package com.group40.dress_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="tags")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Tag {
    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    @Column(name="tag_id")
    private Long tag_id;

    @Column(name="tag_name")
    private String tag_name;

    @Column(name="icon_url")
    private String icon_url;
}
