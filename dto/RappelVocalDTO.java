package com.esaha.backend.voice_reminder.dto;

import com.esaha.backend.administration.model.enums.Language;
import com.esaha.backend.voice_reminder.model.enums.RappelStatus;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class RappelVocalDTO {
    private Long id;
    private Long patientId;
    private String patientName;
    private Long appointmentId;
    private LocalDateTime dateHeure;
    private RappelStatus status;
    private String messageTexte;
    private String fichierAudioPath;
    private String numeroTelephone;
    private Integer tentatives;
    private Integer maxTentatives;
    private LocalDateTime dateCreation;
    private LocalDateTime dateEnvoi;
    private LocalDateTime dateEchec;
    private String raisonEchec;
    private String twilioCallSid;
    private Integer dureeAppel;
}
