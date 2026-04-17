package com.ttn.kafka_user.Controller;

import com.ttn.kafka_user.Entity.User;
import com.ttn.kafka_user.Service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/user")
@FieldDefaults(level = AccessLevel.PRIVATE, makeFinal = true)
@RequiredArgsConstructor
public class UserController {
    UserService userService;
    @PostMapping
    public ResponseEntity<?> save(@RequestBody User user) {
        long id = userService.registerUser(user);
        return  ResponseEntity.status(HttpStatus.CREATED).body(Map.of("id", id,"message","user registered"));
    }

}
