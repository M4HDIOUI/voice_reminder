package com.esaha.backend.voice_reminder.service;

import com.esaha.backend.administration.model.enums.Language;
import com.esaha.backend.voice_reminder.model.ModeleMessage;
import com.esaha.backend.voice_reminder.repository.ModeleMessageRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class MessageTemplateInitializer implements CommandLineRunner {

    private final ModeleMessageRepository modeleMessageRepository;

    @Override
    public void run(String... args) throws Exception {
        initializeMessageTemplates();
    }

    private void initializeMessageTemplates() {
        // French templates
        createTemplateIfNotExists("Rappel RDV FR", 
            "Bonjour {prenom}, vous avez un rendez-vous le {date} à {heure} avec le Dr {medecin}. Merci de confirmer votre présence.",
            Language.FRENCH, "appointment");

        createTemplateIfNotExists("Rappel Prescription FR",
            "Bonjour {prenom}, votre prescription est prête. Vous pouvez la récupérer à la pharmacie.",
            Language.FRENCH, "prescription");

        // English templates
        createTemplateIfNotExists("Appointment Reminder EN",
            "Hello {prenom}, you have an appointment on {date} at {heure} with Dr {medecin}. Please confirm your attendance.",
            Language.ENGLISH, "appointment");

        createTemplateIfNotExists("Prescription Ready EN",
            "Hello {prenom}, your prescription is ready. You can pick it up at the pharmacy.",
            Language.ENGLISH, "prescription");

        // Arabic templates
        createTemplateIfNotExists("تذكير موعد AR",
            "مرحبا {prenom} لديك موعد في {date} في الساعة {heure} مع الدكتور {medecin}. يرجى تأكيد حضورك.",
            Language.ARABIC, "appointment");

        createTemplateIfNotExists("الوصفة جاهزة AR",
            "مرحبا {prenom} وصفتك الطبية جاهزة. يمكنك استلامها من الصيدلية.",
            Language.ARABIC, "prescription");

        log.info("Message templates initialized successfully");
    }

    private void createTemplateIfNotExists(String nom, String contenu, Language langue, String typeRappel) {
        if (modeleMessageRepository.findByNomAndLangue(nom, langue).isEmpty()) {
            ModeleMessage template = ModeleMessage.builder()
                .nom(nom)
                .contenu(contenu)
                .langue(langue)
                .typeRappel(typeRappel)
                .actif(true)
                .build();
            
            modeleMessageRepository.save(template);
            log.info("Created message template: {} for language: {}", nom, langue);
        }
    }
}
