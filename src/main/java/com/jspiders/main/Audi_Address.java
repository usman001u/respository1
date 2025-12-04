package com.jspiders.main;

import jakarta.persistence.*;

@Entity
@Table(name = "Auditorium_Address")
public class Audi_Address {
@Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
private Long Address_id;
@Column(name = "street")
private String Street;
@Column(name = "area")
private String Area;

    public Audi getAudi() {
        return audi;
    }

    @Column(name = "city")
private String city;

    @OneToOne(mappedBy = "address")
    private Audi audi;//On the associated table create reference of the owner

    public void setAudi(Audi audi) {
        this.audi = audi;
    }
    public Long getAddress_id() {
        return Address_id;
    }

    public void setAddress_id(Long Address_id) {
        this.Address_id = Address_id;
    }

    public String getStreet() {
        return Street;
    }

    public void setStreet(String street) {
        Street = street;
    }

    public String getArea() {
        return Area;
    }

    public void setArea(String area) {
        Area = area;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    @Override
    public String toString() {
        return "Audi_Address{" +
                "id=" + Address_id +
                ", Street='" + Street + '\'' +
                ", Area='" + Area + '\'' +
                ", city='" + city + '\'' +
                '}';
    }
}
