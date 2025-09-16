package com.esaha.backend.voice_reminder.controller;

import com.esaha.backend.voice_reminder.dto.RappelVocalDTO;
import com.esaha.backend.voice_reminder.model.RappelVocal;
import com.esaha.backend.voice_reminder.service.RappelVocalService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/voice-reminders")
@RequiredArgsConstructor
public class VoiceReminderController {

    private final RappelVocalService rappelVocalService;

    @PostMapping
    public ResponseEntity<RappelVocal> createReminder(@RequestBody RappelVocalDTO rappelVocalDTO) {
        RappelVocal reminder = rappelVocalService.createRappelVocal(rappelVocalDTO);
        return ResponseEntity.ok(reminder);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<RappelVocal>> getPendingReminders() {
        List<RappelVocal> reminders = rappelVocalService.getPendingReminders();
        return ResponseEntity.ok(reminders);
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<List<RappelVocal>> getPatientReminders(@PathVariable Long patientId) {
        List<RappelVocal> reminders = rappelVocalService.getPatientReminders(patientId);
        return ResponseEntity.ok(reminders);
    }

    @PostMapping("/process")
    public ResponseEntity<String> processReminders() {
        rappelVocalService.processPendingReminders();
        return ResponseEntity.ok("Reminders processing started");
    }

    @PostMapping("/retry")
    public ResponseEntity<String> retryFailedReminders() {
        rappelVocalService.retryFailedReminders();
        return ResponseEntity.ok("Failed reminders retry started");
    }

    @PutMapping("/{id}/status")
    public ResponseEntity<String> updateReminderStatus(
            @PathVariable Long id,
            @RequestParam String status,
            @RequestParam(required = false) String reason) {
        rappelVocalService.updateReminderStatus(id, status, reason);
        return ResponseEntity.ok("Status updated");
    }
}
