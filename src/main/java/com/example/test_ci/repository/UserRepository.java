package com.example.test_ci.repository;

import org.springframework.stereotype.Repository;

import com.example.test_ci.model.User;

import java.util.*;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;


@Repository
public class UserRepository {
    private final Map<Long,User> store = new ConcurrentHashMap<>();
    private final AtomicLong counter = new AtomicLong();
    
    public List<User> findAll(){
        return new ArrayList<>(store.values());
    }

    public Optional<User> findById(Long id){
        return Optional.ofNullable(store.get(id));
    }

    public User save(User user){
        Long id = counter.getAndIncrement();
        user.setId(id);
        store.put(id,user);
        return user;
    }

    public User update(User user){
        store.put(user.getId(),user);
        return user;
    }

    public boolean deleteById(Long id){
        return store.remove(id) != null;
    }

    public boolean existsByEmail(String email){
        return store.values().stream().anyMatch(u->u.getEmail().equalsIgnoreCase(email));
    }
}
