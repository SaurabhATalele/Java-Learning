package com.saurabh;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

///
// @Entity - This annotation is used to indicate that this class is a JPA entity.
// @Id - This annotation is used to indicate that this field is the primary
// key of the entity.
// @GeneratedValue(strategy = GenerationType.IDENTITY) - This annotation is
// used to specify the strategy for generating the primary key.
// @Column(name = "email") - This annotation is used to specify the name of
// the column in the database table.
///

@Entity
public class Users {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public int id;
    public String name;
    public String email;

    public Users(int id, String name, String email) {
        this.name = name;
        this.email = email;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String toString() {
        return "User [id=" + id + ", name=" + name + ", email=" + email + "]";
    }
}
