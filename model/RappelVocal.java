package com.esaha.backend.voice_reminder.model;

import com.esaha.backend.administration.model.Patient;
import com.esaha.backend.appointment.model.Appointment;
import com.esaha.backend.voice_reminder.model.enums.RappelStatus;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "rappel_vocal")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RappelVocal {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "patient_id", nullable = false)
    private Patient patient;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "appointment_id")
    private Appointment appointment;

    @Column(name = "date_heure", nullable = false)
    private LocalDateTime dateHeure;

    @Enumerated(EnumType.STRING)
    @Column(name = "status", nullable = false)
    @Builder.Default
    private RappelStatus status = RappelStatus.PENDING;

    @Column(name = "message_texte", columnDefinition = "TEXT")
    private String messageTexte;

    @Column(name = "fichier_audio_path")
    private String fichierAudioPath;

    @Column(name = "numero_telephone", nullable = false)
    private String numeroTelephone;

    @Column(name = "tentatives")
    @Builder.Default
    private Integer tentatives = 0;

    @Column(name = "max_tentatives")
    @Builder.Default
    private Integer maxTentatives = 3;

    @Column(name = "date_creation")
    @Builder.Default
    private LocalDateTime dateCreation = LocalDateTime.now();

    @Column(name = "date_envoi")
    private LocalDateTime dateEnvoi;

    @Column(name = "date_echec")
    private LocalDateTime dateEchec;

    @Column(name = "raison_echec", columnDefinition = "TEXT")
    private String raisonEchec;

    @Column(name = "twilio_call_sid")
    private String twilioCallSid;

    @Column(name = "duree_appel")
    private Integer dureeAppel; // en secondes
}
