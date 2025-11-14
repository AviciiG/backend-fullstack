package com.packt.cardatabase.car;

import jakarta.persistence.*;

@Entity
public class Car {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String brand;
    private String model;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "owner_id")
    private com.packt.cardatabase.owner.Owner owner;

    public Car() {}
    public Car(String brand, String model) { this.brand = brand; this.model = model; }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }        // для PUT
    public String getBrand() { return brand; }
    public void setBrand(String brand) { this.brand = brand; }
    public String getModel() { return model; }
    public void setModel(String model) { this.model = model; }

    public com.packt.cardatabase.owner.Owner getOwner() { return owner; }
    public void setOwner(com.packt.cardatabase.owner.Owner owner) { this.owner = owner; }
}
