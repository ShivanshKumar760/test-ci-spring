package com.example.test_ci.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.test_ci.model.User;
import com.example.test_ci.services.UserService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/users")
public class UserController {
    private final UserService service;
    public UserController(UserService svc){
        this.service=svc;
    }

    @GetMapping
    public ResponseEntity<List<User>> getAll(){
        return ResponseEntity.ok(service.getAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<User> getById(@PathVariable Long id){
        return ResponseEntity.ok(service.getById(id));
    }

    @PostMapping
    public ResponseEntity<User> create(@Valid @RequestBody User user){
        User creaated = service.create(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(creaated);
    }

    @PatchMapping("/{id}")
    public ResponseEntity<User> patch(@PathVariable Long id, @RequestBody Map<String,Object> updates){
        return ResponseEntity.ok(service.patch(id, updates));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Map<String,String>> delete(@PathVariable Long id){
        service.delete(id);
        return ResponseEntity.ok(Map.of("message","User "+id+" deleted"));
    }

    @GetMapping("/health")
    public ResponseEntity<Map<String , String>> health(){
        return ResponseEntity.ok(Map.of("status","ok"));
    }
}
