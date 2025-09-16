package com.esaha.backend.voice_reminder.service;

import com.esaha.backend.voice_reminder.dto.RappelVocalDTO;
import com.esaha.backend.voice_reminder.model.RappelVocal;

import java.util.List;

public interface RappelVocalService {
    
    RappelVocal createRappelVocal(RappelVocalDTO rappelVocalDTO);
    
    List<RappelVocal> getPendingReminders();
    
    void processPendingReminders();
    
    void processReminder(RappelVocal rappelVocal);
    
    void updateReminderStatus(Long id, String status, String reason);
    
    List<RappelVocal> getPatientReminders(Long patientId);
    
    void retryFailedReminders();
}
