package com.leadingpage.mutavel.service;

import com.leadingpage.mutavel.entity.Carousel; // Você precisará criar essa Entity
import com.leadingpage.mutavel.repository.CarouselRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CarouselService {

    private final CarouselRepository carouselRepository;

    public List<Carousel> listarTodos() {
        return carouselRepository.findAll();
    }

    public List<Carousel> salvarTodos(List<Carousel> slides) {
        List<Long> idsAtuais = slides.stream()
                                      .map(Carousel::getId)
                                      .filter(Objects::nonNull)
                                      .collect(Collectors.toList());
        if (idsAtuais.isEmpty()) {
            carouselRepository.deleteAll();
        } else {
            carouselRepository.deleteAllByIdNotIn(idsAtuais);
        }
        return carouselRepository.saveAll(slides);
    }
}