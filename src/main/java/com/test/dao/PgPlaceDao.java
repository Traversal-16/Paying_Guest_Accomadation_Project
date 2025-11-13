package com.test.dao;

import java.util.List;
import com.test.entity.PgPlace;

public interface PgPlaceDao {
    PgPlace savePgPlace(PgPlace pgPlace);
    PgPlace getPgPlaceById(Long id);
    List<PgPlace> getAllPgPlaces();
    List<PgPlace> getPgPlacesByCity(String city);
    List<PgPlace> getPgPlacesByLocality(String locality);
    List<PgPlace> getPgPlacesByOwnerId(Long ownerId);
    void deletePgPlace(Long id);
}
