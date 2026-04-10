package com.shakhzod.store.services;

import com.shakhzod.store.repositories.ProfileRepository;
import com.shakhzod.store.repositories.UserRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import lombok.AllArgsConstructor;

@AllArgsConstructor
@Service
public class ProfileService {
    private ProfileRepository profileRepository;
    private UserRepository userRepository;

    @Transactional
    public void printLoyalProfiles() {
//        var profiles = profileRepository.findLoyalProfilesWithProjection(5);
        var users = userRepository.findLoyalUsersWithProjection(5);
        users.forEach(user -> {
            System.out.println(user.getId() + ": " + user.getEmail());
        });
    }
}
