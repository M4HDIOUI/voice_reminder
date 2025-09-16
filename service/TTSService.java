package com.esaha.backend.voice_reminder.service;

import com.esaha.backend.administration.model.enums.Language;

public interface TTSService {
    
    String convertTextToSpeech(String text, Language language);
    
    byte[] generateAudioFile(String text, Language language);
    
    String getAudioFilePath(String text, Language language);
}
