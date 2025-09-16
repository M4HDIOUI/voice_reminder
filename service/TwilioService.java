package com.esaha.backend.voice_reminder.service;

public interface TwilioService {
    
    String makeVoiceCall(String phoneNumber, String audioFileUrl);
    
    String getCallStatus(String callSid);
    
    void updateCallStatus(String callSid, String status, Integer duration);
}
