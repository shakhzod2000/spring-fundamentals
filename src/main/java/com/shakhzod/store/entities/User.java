package com.shakhzod.store.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
@Builder
@Entity
@Table(name = "users")
public class User {
    @Id // tell Hibernate this is PK
    @GeneratedValue(strategy = GenerationType.IDENTITY) // with @GeneratedValue, we tell how IDs are generated
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @Column(name = "email", unique = true)
    private String email;

    @Column(name = "password")
    private String password;

    // CascadeType.PERSIST - creates address when creating a user
    // CascadeType.MERGE - merge the changes in the address to the database
    // CascadeType.REMOVE - remove the address when the user is removed
    // CascadeType.REFRESH - refresh the address when the user is refreshed
    // CascadeType.DETACH - detach the address when the user is detached
    // CascadeType.ALL - enable all of them at once
    // orphanRemoval = true - remove the address when it is removed from the list
    @OneToMany(mappedBy = "user", cascade = {CascadeType.PERSIST, CascadeType.REMOVE}, orphanRemoval = true) // this means that 'user' field in Address class is the owner of this relationship
    @Builder.Default
    private List<Address> addresses = new ArrayList<>();

    public void addAddress(Address address) {
        addresses.add(address);
        address.setUser(this);
    }

    public void removeAddress(Address address) {
        addresses.remove(address);
        address.setUser(null);
    }

    @ManyToMany
    @JoinTable(
        name = "user_tags",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "tag_id")
    )
    // since we're using @Builder pattern, new HashSet<>() initialization is ignored without @Builder.Default
    @Builder.Default // initializes 'tags' set with new HashSet<>()
    private Set<Tag> tags = new HashSet<>();

    public void addTag(String tagName) {
        var tag = new Tag(tagName);
        tags.add(tag);
        // add User object to 'users' set in Tag
        tag.getUsers().add(this);
    }

    public void removeTag(String tagName) {
        var tag = new Tag(tagName);
        tags.remove(tag);
        // remove User object from 'users' set in Tag
        tag.getUsers().remove(this);
    }

    // if user is removed, related profile is also removed
    @OneToOne(mappedBy = "user", cascade = CascadeType.REMOVE)
    private Profile profile;

    @ManyToMany
    @JoinTable(
        name = "wishlist",
        joinColumns = @JoinColumn(name = "user_id"),
        inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private Set<Product> wishlist = new HashSet<>();

    public void addFavouriteProduct(Product product) {
        wishlist.add(product);
    }

//    public void addWishlist(Product product) {
//        wishlist.add(product);
//        product.getUsers().add(this);
//    }
//
//    public void removeWishlist(Product product) {
//        wishlist.remove(product);
//        product.getUsers().remove(this);
//    }

    @Override
    public String toString() {
        return getClass().getSimpleName() + "(" +
                "id = " + id + ", " +
                "name = " + name + ", " +
                "email = " + email + ")";
    }
}
