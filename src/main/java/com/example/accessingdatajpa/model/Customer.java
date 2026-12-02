package com.example.accessingdatajpa.model;

import com.example.accessingdatajpa.expections.EmailNotValidException;
import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table (name="customers")
public class Customer {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column (name="first_name", nullable = false, length = 100)
    private String firstName;
    @Column (name = "last_name", nullable = false, length = 100)
    private String lastName;

    @Column(name = "email", unique = true)
    private String email;

    @OneToMany(mappedBy = "c", cascade = CascadeType.ALL, orphanRemoval = true, fetch =FetchType.LAZY)
    private List<Incident> i = new ArrayList<>();

    protected Customer() {}

    public Customer(String firstName, String lastName, String email) throws EmailNotValidException {
        this.firstName = firstName;
        this.lastName = lastName;
        setEmail(email);
    }

    @Override
    public String toString() {
        return String.format("Customer[id=%d, firstName='%s', lastName='%s']", id, firstName, lastName);
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) throws EmailNotValidException {
        if (email.contains("@")) this.email = email;
        else throw new EmailNotValidException("El email no es valido");
    }

    public List<Incident> getI() {
        return i;
    }

    public void setI(List<Incident> i) {
        this.i = i;
    }
}
