package example;

import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
public class EmailService {

    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendNotification(String email, String action) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(email);
        message.setFrom("tewt@icloud.com");

        if ("CREATE".equals(action)) {
            message.setSubject("Регистрация аккаунта");
            message.setText("Здравствуйте! Ваш аккаунт на сайте ваш сайт был успешно создан");
        } else if ("DELETE".equals(action)) {
            message.setSubject("Удаление аккаунта");
            message.setText("Здравствуйте! Ваш аккаунт был удален");
        } else {
            return;
        }

        mailSender.send(message);
    }
}