package mx.ipn.escom.correo.service;

import jakarta.mail.MessagingException;
import jakarta.mail.internet.MimeMessage;
import mx.ipn.escom.correo.exception.EmailSendingException;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.MailException;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.charset.StandardCharsets;

@Service
public class EmailService {
    private final JavaMailSender mailSender;
    private final String from;
    private final long maxAttachmentBytes;

    public EmailService(JavaMailSender mailSender,
                        @Value("${app.mail.from}") String from,
                        @Value("${app.mail.max-attachment-bytes:10485760}") long maxAttachmentBytes) {
        this.mailSender = mailSender;
        this.from = from;
        this.maxAttachmentBytes = maxAttachmentBytes;
    }

    public void send(String to, String subject, String body, boolean html, MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new IllegalArgumentException("El archivo es obligatorio y no puede estar vacío.");
        }
        if (file.getSize() > maxAttachmentBytes) {
            throw new IllegalArgumentException("El archivo supera el límite permitido de 10 MB.");
        }
        if (from == null || from.isBlank()) {
            throw new IllegalStateException("Configura GMAIL_USERNAME para definir el remitente.");
        }
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, StandardCharsets.UTF_8.name());
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject(subject);
            helper.setText(body, html);
            String filename = file.getOriginalFilename();
            helper.addAttachment(filename == null || filename.isBlank() ? "adjunto" : filename,
                    new ByteArrayResource(file.getBytes()), file.getContentType() == null ? "application/octet-stream" : file.getContentType());
            mailSender.send(message);
        } catch (MessagingException | IOException | MailException ex) {
            throw new EmailSendingException("No fue posible enviar el correo.", ex);
        }
    }
}

