package com.shakhzod.store;

import com.shakhzod.store.services.AddressService;
import com.shakhzod.store.services.ProductService;
import com.shakhzod.store.services.ProfileService;
import com.shakhzod.store.services.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.math.BigDecimal;


@SpringBootApplication
public class StoreApplication {

    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(StoreApplication.class, args);

        // create instance of UserService
        var service = context.getBean(ProductService.class);
        service.fetchPaginatedProducts(0, 10);

//        var user = User.builder()
//                .name("Shakhzod")
//                .email("shakhzod@gmail.com")
//                .password("1234")
////                .profile(profile)
//                .build();

        // finding user by id
//        var user = service.findById(1L).orElseThrow();
//        System.out.println(user.getEmail());

        // finding all users and printing email of each
//        service.findAll().forEach(u -> System.out.println(u.getEmail()));

        // deleting a user by ID
//        service.deleteById(1L);

//        var address = Address.builder()
//                .street("123 Main St")
//                .city("New York")
//                .zip("12345")
//                .state("NY")
//                .build();
//
//        user.addAddress(address); // add address to List<Address>

//        var tag = new Tag("tag1");
//        user.getTags().add(tag);
//        tag.getUsers().add(user);

//        var profile = Profile.builder()
//                    .bio("bio")
//                    .phoneNumber("123456789")
//                    .loyaltyPoints(100)
//                    // .user(user)
//                    .build();
//        user.addTag("tag1");
//        user.setProfile(profile);
//        profile.setUser(user);
//        System.out.println(user);

    }

}
