package com.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document
public class Card {
    @Id
    private String id;
    private String title;
    private String description;
    private String status;
    private Integer position;
    private LocalDateTime dueDate;
}
