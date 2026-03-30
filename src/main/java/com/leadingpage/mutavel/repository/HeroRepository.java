package com.leadingpage.mutavel.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.leadingpage.mutavel.entity.Hero;

public interface HeroRepository extends JpaRepository<Hero, Long>{
    
}
