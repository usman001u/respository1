package com.jspiders.main;

import jakarta.persistence.*;
import jakarta.persistence.OneToMany;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "Audi2")
public class Audi {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long Audi_id;
    @Column(name = "audi_name")
    private String audi_name;

    @Column(name = "seatrows")
    private Integer seatrows;

    @Column(name = "seatcolumns")
    private Integer seatcolumns;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "Address_id")
    private Audi_Address address;//it will automatically link to the audiaddress
    //Create a global non-static reference variable of the associated class

   @OneToMany(cascade = CascadeType.ALL,orphanRemoval = true)
   @JoinColumn(name = "audi_id")//Creates foriegn key in shows table
    private List<Shows> shows = new ArrayList<>();//--> its like private Shows shows!

   @OneToOne(cascade = CascadeType.ALL)
   @JoinColumn(name = "audi_properties_id")
   private Audi_Properties audi_properties;

    public Audi_Properties getAudi_properties() {
        return audi_properties;
    }

    public void setAudi_properties(Audi_Properties audi_properties) {
        this.audi_properties = audi_properties;
    }

    public Long getAudi_id() {
        return Audi_id;
    }

    public void setAudi_id(Long Audi_id) {
        this.Audi_id = Audi_id;
    }

    public String getAudi_name() {
        return audi_name;
    }

    public void setAudi_name(String audi_name) {
        this.audi_name = audi_name;
    }

    public Integer getSeatrows() {
        return seatrows;
    }

    public void setSeatrows(Integer seatrows) {
        this.seatrows = seatrows;
    }

    public Integer getSeatcolumns() {
        return seatcolumns;
    }

    public void setSeatcolumns(Integer seatcolumns) {
        this.seatcolumns = seatcolumns;
    }

    public Audi_Address getAddress() {
        return address;
    }

    public List<Shows> getShows() {
        return shows;
    }

    public void setShows(List<Shows> shows) {
        this.shows = shows;
    }

    public void setAddress(Audi_Address address) {
        this.address = address;
    }


    @Override
    public String toString() {
        return "Audi{" +
                "id=" + Audi_id +
                ", audi_name='" + audi_name + '\'' +
                ", seatrows=" + seatrows +
                ", seatcolumns=" + seatcolumns +
                ", address=" + address +
                '}';
    }
}
