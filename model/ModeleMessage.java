package com.esaha.backend.voice_reminder.model;

import com.esaha.backend.administration.model.enums.Language;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "modele_message")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModeleMessage {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "nom", nullable = false, length = 100)
    private String nom;

    @Column(name = "contenu", nullable = false, columnDefinition = "TEXT")
    private String contenu;

    @Enumerated(EnumType.STRING)
    @Column(name = "langue", nullable = false)
    private Language langue;

    @Column(name = "type_rappel", length = 50)
    private String typeRappel; // ex: "appointment", "prescription", "result"

    @Column(name = "actif")
    @Builder.Default
    private Boolean actif = true;

    @Column(name = "date_creation")
    @Builder.Default
    private java.time.LocalDateTime dateCreation = java.time.LocalDateTime.now();

    @Column(name = "date_modification")
    private java.time.LocalDateTime dateModification;
}
