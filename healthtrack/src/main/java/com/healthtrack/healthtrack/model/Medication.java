package com.healthtrack.healthtrack.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "medications")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Medication {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    @Column(length = 1000)
    private String description;

    private Integer stock;



    //  Relation avec Consultation
    @ManyToOne
    @JoinColumn(name = "consultation_id", nullable = false)
    private Consultation consultation;

    //  Relation avec Medication
    @ManyToOne
    @JoinColumn(name = "medication_id", nullable = false)
    private Medication medication;
}
