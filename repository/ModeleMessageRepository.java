package com.esaha.backend.voice_reminder.repository;

import com.esaha.backend.administration.model.enums.Language;
import com.esaha.backend.voice_reminder.model.ModeleMessage;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ModeleMessageRepository extends JpaRepository<ModeleMessage, Long> {

    List<ModeleMessage> findByLangueAndActifTrue(Language langue);

    Optional<ModeleMessage> findByNomAndLangue(String nom, Language langue);

    List<ModeleMessage> findByTypeRappelAndLangueAndActifTrue(String typeRappel, Language langue);
}
