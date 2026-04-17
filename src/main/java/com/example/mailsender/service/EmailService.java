package com.example.mailsender.service;

import jakarta.mail.internet.MimeMessage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;
import java.util.Set;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Value("${spring.mail.username}")
    private String fromEmail;

    private static final String SUBJECT = "Application for Java Backend Developer";
    private static final String BODY_TEMPLATE = "Dear Team,\n\n" +
            "I hope you are doing well.\n\n" +
            "I am writing to express my interest in the Java Backend Developer position at your organization. With over 3.2 years of experience in building scalable backend applications using Java, Spring Boot, and Microservices architecture,\n\n" +
            "Notice period: Immediate Joiner\n\n" +
            "You can view and download my resume here:\n\n" +
            "https://drive.google.com/file/d/1VtQbEn1uRbunNoSf_c32il7M75EoLtls/view?usp=sharing\n\n" +
            "Looking forward to your response.\n\n" +
            "Best regards,\n" +
            "Ramu Singh Lodhi\n\n" +
            "📞 +91-9589303014\n\n" +
            "LinkedIn: https://www.linkedin.com/in/ramu-lodhi-67611a241/\n" +
            "GitHub: https://github.com/rsingh-thakur";

    public void sendApplicationEmail(String toEmail, MultipartFile attachment) throws Exception {
        MimeMessage message = mailSender.createMimeMessage();
        
        // Use true for multipart message if attachment exists
        MimeMessageHelper helper = new MimeMessageHelper(message, attachment != null && !attachment.isEmpty());
        
        String personalizedGreeting = extractRecipientName(toEmail);
        String body = BODY_TEMPLATE.replace("Dear Team,", "Dear " + personalizedGreeting + ",");

        helper.setFrom(fromEmail);
        helper.setTo(toEmail);
        helper.setSubject(SUBJECT);
        helper.setText(body);
        
        if (attachment != null && !attachment.isEmpty()) {
            helper.addAttachment(attachment.getOriginalFilename(), attachment);
        }
        
        mailSender.send(message);
    }

    private String extractRecipientName(String email) {
        try {
            String[] parts = email.split("@");
            if (parts.length < 2) return "Team";

            String handle = parts[0];
            String domain = parts[1].split("\\.")[0];

            // List of common email providers where the handle (name) is more useful
            Set<String> providers = Set.of("gmail", "yahoo", "outlook", "hotmail", "icloud", "live");

            if (providers.contains(domain.toLowerCase())) {
                // If it's a common provider, clean up the handle (e.g., "john.doe" -> "John Doe")
                String name = handle.replaceAll("[._0-9]+", " ").trim();
                if (name.isEmpty()) return "Team";
                
                // Capitalize first letters
                StringBuilder result = new StringBuilder();
                for (String word : name.split(" ")) {
                    if (!word.isEmpty()) {
                        result.append(Character.toUpperCase(word.charAt(0)))
                              .append(word.substring(1).toLowerCase())
                              .append(" ");
                    }
                }
                return result.toString().trim();
            } else {
                // For professional domains, use the organization name (e.g., "google")
                return domain.substring(0, 1).toUpperCase() + domain.substring(1).toLowerCase();
            }
        } catch (Exception e) {
            return "Team";
        }
    }
}
