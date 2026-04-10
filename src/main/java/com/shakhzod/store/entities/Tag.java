package com.shakhzod.store.entities;

import jakarta.persistence.*;
import lombok.*;

import java.util.HashSet;
import java.util.Set;


@Getter
@Setter
@NoArgsConstructor
@ToString
@Entity
@Table(name = "tags")
public class Tag {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id")
    private Long id;

    @Column(name = "name")
    private String name;

    @ManyToMany(mappedBy = "tags") // this means that 'tags' field in User class is the owner of this relationship
    @ToString.Exclude // exclude 'users' field from ToString to avoid infinite recursion
    private Set<User> users = new HashSet<>();

    public Tag(String name) {
        this.name = name;
    }

    public void addUser(User user) {
        users.add(user);
    }
}
