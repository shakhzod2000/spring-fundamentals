package com.shakhzod.store.repositories;


import com.shakhzod.store.dtos.UserSummary;
import com.shakhzod.store.entities.User;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends CrudRepository<User, Long> {
    // @EntityGraph is to load related entities only in this method
    @EntityGraph(attributePaths = {"tags", "addresses"})
    Optional<User> findByEmail(String email);

    // to use custom method name that doesn't follow Spring's naming conventions, you MUST explicitly give it a @Query annotation so Spring doesn't try to guess what the name means
    @EntityGraph(attributePaths = {"addresses"})
    @Query("select u from User u") // JPQL query
    List<User> findAllWithAddresses();

    // using UserSummary Spring Interface Projection
    @Query("select u.id as id, u.email as email from User u where u.profile.loyaltyPoints > :loyaltyPoints order by u.email")
    List<UserSummary> findLoyalUsersWithProjection(@Param("loyaltyPoints") int loyaltyPoints);
}
