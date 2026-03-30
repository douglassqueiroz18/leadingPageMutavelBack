package com.leadingpage.mutavel.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Table(name = "hero_section")
@Data // Gera getters, setters e toString via Lombok
public class Hero {

    @Id
    private Long id;

    private String titleStart;
    private String highlight;
    private String titleEnd;

    @Column(columnDefinition = "TEXT")
    private String description;
}