package com.tdea.carstdea.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import lombok.*;

import java.io.Serializable;

@Entity
@Data
@ToString
public class Car implements Serializable {
    @Id
    @GeneratedValue
    private Long id;
    private @NonNull String name;

    public Car() {
    }

    public Car(Long id, @NonNull String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public @NonNull String getName() {
        return name;
    }

    public void setName(@NonNull String name) {
        this.name = name;
    }
}
