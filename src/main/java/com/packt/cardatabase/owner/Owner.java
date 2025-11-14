package com.packt.cardatabase.owner;

import jakarta.persistence.*;
import java.util.List;
import com.fasterxml.jackson.annotation.JsonIgnore;

@Entity
public class Owner {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstname;
    private String lastname;

    @OneToMany(mappedBy = "owner", cascade = CascadeType.ALL)
    @JsonIgnore                      // чтобы при отдаче Owner не происходила рекурсия по cars
    private List<com.packt.cardatabase.car.Car> cars;

    public Owner() {}
    public Owner(String firstname, String lastname) {
        this.firstname = firstname;
        this.lastname = lastname;
    }

    public Long getId() { return id; }
    public String getFirstname() { return firstname; }
    public void setFirstname(String firstname) { this.firstname = firstname; }
    public String getLastname() { return lastname; }
    public void setLastname(String lastname) { this.lastname = lastname; }
    public List<com.packt.cardatabase.car.Car> getCars() { return cars; }
    public void setCars(List<com.packt.cardatabase.car.Car> cars) { this.cars = cars; }
}
