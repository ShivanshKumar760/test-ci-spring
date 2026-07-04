package com.example.test_ci.services;

import java.util.List;
import java.util.Map;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.example.test_ci.model.User;
import com.example.test_ci.repository.UserRepository;

@Service
public class UserService {
    private final UserRepository repo;

    public UserService(UserRepository repo){
        this.repo = repo;
    }

    public List<User> getAll(){
        return repo.findAll();
    }

    public User getById(Long id){
        return repo.findById(id).orElseThrow(()->new ResponseStatusException(
            HttpStatus.NOT_FOUND,"User "+id+" not found"
        ));
    }

    public User create(User user){
        if(repo.existsByEmail(user.getEmail())){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,"Email already exists"
            );
        }
        return repo.save(user);
    }

    public User patch(Long id,Map<String,Object> updates){
        User user=getById(id);
        if(updates.containsKey("name")){
            String name = (String) updates.get("name");
            if(name == null || name.isBlank()){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Name must not be blank");
            }
            user.setName(name);
        }
        if(updates.containsKey("email")){
            String email = (String) updates.get("email");
            if(email == null || email.isBlank()){
                throw new ResponseStatusException(HttpStatus.BAD_REQUEST,"Email must not be blank");
            }

            if(!email.equalsIgnoreCase(user.getEmail()) && repo.existsByEmail(email)){
                throw new ResponseStatusException(HttpStatus.CONFLICT, "Email already exist");
            }
            user.setEmail(email);
        }
        return repo.update(user);
    }

    public void delete(Long id){
        boolean removed = repo.deleteById(id);
        if(!removed){
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "User "+id+" not found");
        }
    }
}
