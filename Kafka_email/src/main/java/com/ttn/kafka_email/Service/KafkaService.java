package com.ttn.kafka_email.Service;

import com.ttn.kafka_email.DTO.UserDto;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@FieldDefaults(level = AccessLevel.PRIVATE,makeFinal = true)
@RequiredArgsConstructor
public class KafkaService {
    JavaMailSender javaMailSender;
    @KafkaListener(topics = "user-topic", groupId = "my-group",containerFactory = "kafkaListenerContainerFactory")
    public void sendEmail(UserDto emailDto) {
        SimpleMailMessage message = new SimpleMailMessage();
        message.setTo(emailDto.getToEmail());
        message.setSubject(emailDto.getSubject());
        message.setText(emailDto.getContent());
        javaMailSender.send(message);

    }
}
