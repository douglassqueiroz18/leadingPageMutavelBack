package com.leadingpage.mutavel.repository;

import com.leadingpage.mutavel.entity.NavBar;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface NavBarRepository extends JpaRepository<NavBar, Long> {
}