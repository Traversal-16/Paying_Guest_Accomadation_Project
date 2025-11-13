package com.test.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.test.entity.PgPlace;

public interface PgPlaceRepository extends JpaRepository<PgPlace, Long> {

    List<PgPlace> findByLocality(String locality);

    List<PgPlace> findByCity(String city);

    List<PgPlace> findByOwnerId(Long ownerId);
}

