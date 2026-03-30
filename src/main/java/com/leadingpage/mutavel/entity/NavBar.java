package com.leadingpage.mutavel.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "navbar_settings")
public class NavBar {

    @Id
    private Long id = 1L;

    private String logoText;
    private String logoSuffix;
    private String buttonText;

    // Getters e Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getLogoText() { return logoText; }
    public void setLogoText(String logoText) { this.logoText = logoText; }
    public String getLogoSuffix() { return logoSuffix; }
    public void setLogoSuffix(String logoSuffix) { this.logoSuffix = logoSuffix; }
    public String getButtonText() { return buttonText; }
    public void setButtonText(String buttonText) { this.buttonText = buttonText; }
}