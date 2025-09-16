package com.group40.dress_service.entity;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class CategoryTagId implements Serializable {
    private Long category_id;
    private Long tag_id;
}
