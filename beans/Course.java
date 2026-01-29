package com.demo.FinDemy.beans;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDate;

@Data


@Entity
//@Table (name="courses")
public class Course {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY )
    private int cid;
    private String cname;
    private int duration;
    private LocalDate startDate;
    @ManyToOne
    @JoinColumn(name="trainer_id")
    @JsonBackReference
    private Trainer trainer;

}
