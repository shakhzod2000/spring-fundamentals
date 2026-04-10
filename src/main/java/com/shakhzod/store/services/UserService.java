package com.shakhzod.store.services;


import com.shakhzod.store.repositories.AddressRepository;
import com.shakhzod.store.repositories.ProfileRepository;
import org.springframework.stereotype.Service;

import com.shakhzod.store.entities.Address;
import com.shakhzod.store.entities.User;
import com.shakhzod.store.repositories.UserRepository;
import jakarta.persistence.EntityManager;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;


@AllArgsConstructor
@Service
public class UserService {
    private final UserRepository userRepository;
    private final ProfileRepository profileRepository;
    private final EntityManager entityManager;
    private final AddressRepository addressRepository;

    @Transactional
    public void showEntityStates() {
        var user = User.builder()
                .name("Shakhzod")
                .email("shakhzod@gmail.com")
                .password("1234")
                .build();

        if (entityManager.contains(user))
            System.out.println("Persistent");
        else
            System.out.println("Transient / Detached");

        userRepository.save(user);

        if (entityManager.contains(user))
            System.out.println("Persistent");
        else
            System.out.println("Transient / Detached");
    }

    @Transactional
    public void showRelatedEntities() {
        // var profile = profileRepository.findById(2L).orElseThrow(); // no persistance context here without @Transactional
        var user = userRepository.findById(2L).orElseThrow();
        // System.out.println(profile.getUser().getEmail()); // lazy loading issue here without @Transactional
        System.out.println(user.getAddresses().get(0).getStreet()); // lazy loading issue here without @Transactional
    }

    public void fetchAddress() {
        var address = addressRepository.findById(3L).orElseThrow();
        System.out.println(address.getCity());
    }

    @Transactional
    public void fetchUser() {
        var user = userRepository.findByEmail("shakhzod@gmail.com").orElseThrow();
       System.out.println(user); // fetches the address and other related entities causing LazyInitializationException(if no @Transactional) since DB connection is closed after fetching User object
        // System.out.println(user.getId());
    }

    @Transactional
    public void fetchUsers() {
        var users = userRepository.findAllWithAddresses();
        users.forEach(u -> {
            System.out.println(u);
            u.getAddresses().forEach(System.out::println);
        });
    }

    public void persistRelated() {
        var user = User.builder()
                .name("Shakhzod")
                .email("shakhzod@gmail.com")
                .password("1234")
                .build();

        var address = Address.builder()
                    .street("123 Main St")
                    .city("New York")
                    .zip("12345")
                    .state("NY")
                    .build();

        user.addAddress(address);
        userRepository.save(user);
    }

    @Transactional
    public void deleteRelated() {
//        userRepository.deleteById(1L);
        // findById() is transactional method, 
        var user = userRepository.findById(2L).orElseThrow();
        // no persistence context here, so we need to save the user
        var address = user.getAddresses().getFirst();
        user.removeAddress(address);
        userRepository.save(user);
    }
}
