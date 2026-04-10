package com.shakhzod.store.repositories;

import com.shakhzod.store.dtos.UserSummary;
import com.shakhzod.store.entities.Profile;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ProfileRepository extends CrudRepository<Profile, Long> {
    // @EntityGraph is to load related entities only in this method
    @EntityGraph(attributePaths = "user")
    List<Profile> findByLoyaltyPointsGreaterThan(int loyaltyPoints);

    // using JPQL query
    @Query("select p from Profile p where p.loyaltyPoints > :loyaltyPoints order by p.user.email")
    @EntityGraph(attributePaths = "user")
    List<Profile> findLoyalProfiles(@Param("loyaltyPoints") int loyaltyPoints);

    // using UserSummary Spring Interface Projection
    @Query("select p.id as id, p.user.email as email from Profile p where p.loyaltyPoints > :loyaltyPoints order by p.user.email")
    @EntityGraph(attributePaths = "user")
    List<UserSummary> findLoyalProfilesWithProjection(@Param("loyaltyPoints") int loyaltyPoints);
}