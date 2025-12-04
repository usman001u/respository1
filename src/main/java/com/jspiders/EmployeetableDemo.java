package com.jspiders;


import jakarta.persistence.*;

@Entity
@Table(name = "emptable")
public class EmployeetableDemo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(name = "ename")
    private String ename;

    @Column(name = "marks")
    private String marks;

    @Column(name = "gmail")
    private String gmail;

    @Transient //These Will Not Store In Db
    private static final String companyName = "jsp";
}
