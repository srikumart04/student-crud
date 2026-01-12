package com.example.studentcrud.model;

import jakarta.persistence.*; // maps java objects to database tables

@Entity // marks class as database entity
@Table(name="students") // database table name
public class student {

    @Id // primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // auto generates primary key values
    private Long id;

    @Column(name = "name", nullable = false)  // marks field to database column
    private String name;

    @Column(name = "email", nullable = false, unique = true)
    private String email;

    @Column(name = "age")
    private Integer age;

    // constructors
    public student() {}

    public student(String name, String email, Integer age){
        this.name = name;
        this.email = email;
        this.age = age;
    }
    // getters and setters
    public Long getId() {return id;}
    public void setId(Long id) {this.id = id;}
    public String getName() {return name;}
    public void setName(String name) {this.name = name;}
    public String getEmail() {return email;}
    public void setEmail(String email) {this.email = email;}
    public Integer getAge() {return age;}
    public void setAge(Integer age) {this.age = age;}

}
