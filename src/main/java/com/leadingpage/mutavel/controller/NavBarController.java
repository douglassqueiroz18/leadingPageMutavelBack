package com.leadingpage.mutavel.controller;

import com.leadingpage.mutavel.entity.NavBar;
import com.leadingpage.mutavel.service.NavBarService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/navbar")
public class NavBarController {

    @Autowired
    private NavBarService service;

    @GetMapping
    public ResponseEntity<NavBar> getNavBar() {
        return ResponseEntity.ok(service.getNavBar());
    }

    @PostMapping
    public ResponseEntity<NavBar> updateNavBar(@RequestBody NavBar data) {
        NavBar updated = service.updateNavBar(data);
        return ResponseEntity.ok(updated);
    }
}