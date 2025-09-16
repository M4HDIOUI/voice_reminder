package com.esaha.backend.voice_reminder.dto;

import com.esaha.backend.administration.model.enums.Language;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ModeleMessageDTO {
    private Long id;
    private String nom;
    private String contenu;
    private Language langue;
    private String typeRappel;
    private Boolean actif;
    private LocalDateTime dateCreation;
    private LocalDateTime dateModification;
}
