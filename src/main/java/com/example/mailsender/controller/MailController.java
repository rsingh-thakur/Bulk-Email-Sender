package com.example.mailsender.controller;

import com.example.mailsender.service.EmailService;
import com.example.mailsender.service.ExcelService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.*;

@RestController
@RequestMapping("/api/mail")
@CrossOrigin(origins = "*")
public class MailController {

    @Autowired
    private ExcelService excelService;

    @Autowired
    private EmailService emailService;

    @PostMapping("/send")
    public ResponseEntity<Map<String, Object>> sendBulkMails(
            @RequestParam(value = "file", required = false) MultipartFile file,
            @RequestParam(value = "manualEmails", required = false) String manualEmails,
            @RequestParam(value = "attachment", required = false) MultipartFile attachment) {
        
        Map<String, Object> response = new HashMap<>();
        Set<String> allEmails = new LinkedHashSet<>();

        try {
            // 1. Process Excel
            if (file != null && !file.isEmpty()) {
                allEmails.addAll(excelService.extractEmails(file));
            }

            // 2. Process Manual Input
            if (manualEmails != null && !manualEmails.trim().isEmpty()) {
                String[] split = manualEmails.split("[ ,\\n]+");
                for (String e : split) {
                    String trimmed = e.trim();
                    if (trimmed.contains("@")) {
                        allEmails.add(trimmed);
                    }
                }
            }

            if (allEmails.isEmpty()) {
                response.put("success", false);
                response.put("error", "No email addresses provided.");
                return ResponseEntity.badRequest().body(response);
            }

            // 3. Send Mails
            int sentCount = 0;
            List<String> failedEmails = new ArrayList<>();

            for (String email : allEmails) {
                try {
                    emailService.sendApplicationEmail(email, attachment);
                    sentCount++;
                } catch (Exception e) {
                    failedEmails.add(email + ": " + e.getMessage());
                }
            }

            response.put("success", true);
            response.put("sentCount", sentCount);
            response.put("total", allEmails.size());
            response.put("failed", failedEmails);
            response.put("message", "Sent " + sentCount + " of " + allEmails.size() + " successfully.");
            
            return ResponseEntity.ok(response);

        } catch (Exception e) {
            response.put("success", false);
            response.put("error", e.getMessage());
            return ResponseEntity.status(500).body(response);
        }
    }
}
