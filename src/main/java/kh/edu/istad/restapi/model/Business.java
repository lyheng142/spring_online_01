package kh.edu.istad.restapi.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;


import java.util.List;
import java.util.UUID;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "e1_business")

public class Business {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
private UUID id;
    @Column(unique = true, nullable = false, length = 50)
private String brand;
    @Column(nullable = false, length = 50)
private String description;

private Boolean isActive;

@OneToMany(mappedBy = "business")
private List<Product> products;

}
