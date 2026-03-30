package com.leadingpage.mutavel.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Carousel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String url;
    private String title;
}