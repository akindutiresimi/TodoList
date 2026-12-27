package com.data.models;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document
public class BoardList {

    @Id
    private String id;
    private String name;
    private Integer position;

}
