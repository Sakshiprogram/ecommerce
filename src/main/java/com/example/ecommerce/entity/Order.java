package com.example.ecommerce.entity;

import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name="orders")
public class Order {

@Id
@GeneratedValue
private Long id;

private String userEmail;

private LocalDateTime orderDate;

private double totalAmount;

@OneToMany(mappedBy="order",cascade = CascadeType.ALL)

private List<OrderItem>items = new ArrayList<>();

}
