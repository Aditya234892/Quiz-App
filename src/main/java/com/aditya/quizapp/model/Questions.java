package com.aditya.quizapp.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data // For not writing the getter and setter funtions on our own
@Entity // For Mapping to the db
public class Questions {
    @Id // For Primary key in db
    @GeneratedValue(strategy = GenerationType.IDENTITY) // To generate the id automatically
    private Integer id;
    private String questiontitle;
    private String option1;
    private String option2;
    private String option3;
    private String option4;
    private String rightanswer;
    private String difficultylevel;
    private String category;
}