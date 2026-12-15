package com.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document
public class Board {
    @Id
    private Long id;
    private String title;
    private String description;
    private String visibility;
    private LocalDateTime createdAt;

}
