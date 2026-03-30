package com.leadingpage.mutavel.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.leadingpage.mutavel.entity.Hero;
import com.leadingpage.mutavel.repository.HeroRepository;

@Service
public class HeroService {

    @Autowired
    private HeroRepository repository;

    public Hero getHeroData() {
        return repository.findById(1L).orElse(new Hero());
    }

    @Transactional
    public Hero updateHero(Hero newData) {
        return repository.findById(1L).map(existingHero -> {
            existingHero.setTitleStart(newData.getTitleStart());
            existingHero.setHighlight(newData.getHighlight());
            existingHero.setTitleEnd(newData.getTitleEnd());
            existingHero.setDescription(newData.getDescription());
            return repository.save(existingHero); // Atualiza o existente
        }).orElseGet(() -> {
            newData.setId(1L); // Define o ID 1 manualmente na primeira vez
            return repository.save(newData);
        });
    }
}