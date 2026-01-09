package org.example.services;

import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.example.entities.UserDetails;
import org.example.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
//@ConditionalOnProperty(prefix = "test", value = "enabled", havingValue = "x", matchIfMissing = false)
public class UserService {
    @Autowired
    UserRepository userRepository;




    @PersistenceContext
    EntityManager entityManager;

    @Async
    public Optional<UserDetails> getUserById(long id) {
        return userRepository.findById(id);
//        return Optional.ofNullable(entityManager.find(UserDetails.class, id));

//        entityManager.createNativeQuery("");
    }

    public List<UserDetails> getUsers() {
        return userRepository.findAll();
    }

    public void save(UserDetails user) {
        userRepository.save(user);
    }
}
