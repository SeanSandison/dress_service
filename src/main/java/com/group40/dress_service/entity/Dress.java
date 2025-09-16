package com.group40.dress_service.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name="dresses")
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @Builder
public class Dress{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="dress_id")
    private Long dress_id;

    @Column(name="dress_name")
    private String dress_name;

    @Column(name="dress_des")
    private String dress_des;

    @Column(name="img_url")
    private String img_url;

    @Column(name="designer")
    private String designer;

    @Column(name="rent_price")
    private Double rent_price;

}