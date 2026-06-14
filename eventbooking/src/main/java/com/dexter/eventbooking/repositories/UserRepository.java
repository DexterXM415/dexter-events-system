package com.dexter.eventbooking.repositories;

import com.dexter.eventbooking.models.User;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.Optional;

public interface UserRepository extends MongoRepository<User, String> {
    
    // This custom query helper will be crucial for login and uniqueness checks later
    Optional<User> findByEmail(String email);
}