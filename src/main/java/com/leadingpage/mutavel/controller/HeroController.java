package com.leadingpage.mutavel.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.leadingpage.mutavel.entity.Hero;
import com.leadingpage.mutavel.service.HeroService;

@RestController
@RequestMapping("/api/hero")
public class HeroController {

    @Autowired
    private HeroService service;

    @GetMapping
    public Hero getHero() {
        return service.getHeroData();
    }

    @PostMapping
    public Hero saveHero(@RequestBody Hero data) {
        return service.updateHero(data);
    }
}