package com.gaston.printhub.entity;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
@Entity
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "figuras")
@Getter
@Setter
@Builder
public class Figura {
     @Id
     @GeneratedValue(strategy = GenerationType.IDENTITY)
     private Long id;
     @Column(nullable = false)
     private String nombre;
     @Column(columnDefinition = "TEXT")
     private String descripcion;
     @Column(nullable = false)
     private BigDecimal precio;
     private String categoria;
}
