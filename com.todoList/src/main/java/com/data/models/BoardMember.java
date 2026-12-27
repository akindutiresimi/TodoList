package com.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class BoardMember {
    @Id
    private String id;
    private BoardRole role;

}
