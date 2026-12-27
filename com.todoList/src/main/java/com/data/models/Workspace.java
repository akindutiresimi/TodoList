package com.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Data
@Document
public class Workspace {

    @Id
    private String id;
    private String name;
    private String description;
    private LocalDateTime createdAt;
}
