package com.leadingpage.mutavel.controller;

import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.leadingpage.mutavel.entity.Carousel;
import com.leadingpage.mutavel.service.CarouselService;
import com.leadingpage.mutavel.service.StorageService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/Carousel")
@RequiredArgsConstructor
@CrossOrigin(origins = "http://localhost:4200")
public class CarouselController {
    
    private final StorageService storageService;
    private final CarouselService carouselService;

    @GetMapping
    public ResponseEntity<List<Carousel>> getSlides() {
        return ResponseEntity.ok(carouselService.listarTodos());
    }

    @PostMapping("/salvar-todos")
    public ResponseEntity<List<Carousel>> salvarTodos(@RequestBody List<Carousel> slides) {
        return ResponseEntity.ok(carouselService.salvarTodos(slides));
    }

    @GetMapping("/upload-url")
    public ResponseEntity<Map<String, String>> getUploadUrl(
            @RequestParam String nomeArquivo, 
            @RequestParam String contentType) {
        
        String url = storageService.gerarPresignedUrl(nomeArquivo, contentType);
        return ResponseEntity.ok(Map.of("url", url));
    }
}