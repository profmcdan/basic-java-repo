package com.profmcdan.demo.model;

import jakarta.persistence.Id;
import lombok.Data;
import org.springframework.data.mongodb.core.mapping.Document;

import java.util.Date;

@Document
@Data
public class Review {
    @Id
    private String id;
    private Long bookId;
    private String reviewerName;
    private String reviewerEmail;
    private String comment;
    private int rating;
    private Date createdAt;
}
