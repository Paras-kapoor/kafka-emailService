package com.ttn.kafka_user.Service;

import com.ttn.kafka_user.DTO.UserDto;
import com.ttn.kafka_user.Entity.User;
import com.ttn.kafka_user.Repository.UserRepository;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import lombok.extern.slf4j.Slf4j;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@Slf4j
@RequiredArgsConstructor
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
public class UserService {
    UserRepository userRepository;

    KafkaTemplate<String, UserDto> kafkaTemplate;
    public long registerUser( User user) {
        Boolean exists = userRepository.existsByEmail(user.getEmail());
        if(exists) {
            throw new RuntimeException("User already exists");
        }

        User user1 = new User();
        user1.setUsername(user.getUsername());
        user1.setEmail(user.getEmail());
        userRepository.save(user1);
        UserDto dto = new UserDto();
        dto.setToEmail(user.getEmail());
        dto.setSubject("Register User");
        dto.setContent("User Registration Successful");

        log.info("Sending message");
        kafkaTemplate.send("user-topic", dto);
        return user1.getId();

    }
}
