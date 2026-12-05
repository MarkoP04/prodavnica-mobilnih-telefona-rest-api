package com.start.dao;

import com.start.entity.Kupac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface KupacRepository extends JpaRepository<Kupac, Integer> {
    Optional<Kupac> findByUsername(String username);

}
