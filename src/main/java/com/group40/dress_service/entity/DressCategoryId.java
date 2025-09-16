package com.group40.dress_service.entity;

import jakarta.persistence.Embeddable;
import java.io.Serializable;
import lombok.*;

@Embeddable
@Getter @Setter @NoArgsConstructor @AllArgsConstructor @EqualsAndHashCode
public class DressCategoryId implements Serializable {
    private Long dress_id;
    private Long category_id;
}
