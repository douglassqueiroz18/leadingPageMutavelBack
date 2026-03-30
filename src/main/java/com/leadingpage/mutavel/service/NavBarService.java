package com.leadingpage.mutavel.service;

import com.leadingpage.mutavel.entity.NavBar;
import com.leadingpage.mutavel.repository.NavBarRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class NavBarService {

    @Autowired
    private NavBarRepository repository;

    public NavBar getNavBar() {
        return repository.findById(1L).orElseGet(() -> {
            NavBar defaultNav = new NavBar();
            defaultNav.setLogoText("Nome");
            defaultNav.setLogoSuffix("Loja");
            defaultNav.setButtonText("Consultor Online");
            return defaultNav;
        });
    }

    @Transactional
    public NavBar updateNavBar(NavBar newData) {
        NavBar existing = repository.findById(1L).orElse(new NavBar());
        
        existing.setLogoText(newData.getLogoText());
        existing.setLogoSuffix(newData.getLogoSuffix());
        existing.setButtonText(newData.getButtonText());
        
        return repository.save(existing);
    }
}