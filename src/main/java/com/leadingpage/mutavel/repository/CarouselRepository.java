package com.leadingpage.mutavel.repository;

import com.leadingpage.mutavel.entity.Carousel;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface CarouselRepository extends JpaRepository<Carousel, Long> {
    void deleteAllByIdNotIn(List<Long> ids);
}