package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.service.PgPlaceService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name = "PG Place Controller")
@RequestMapping("api/v1/pg")
public class PgPlaceController {

    @Autowired
    private PgPlaceService pgPlaceService;

    @GetMapping("/city/{city}")
    @Operation(summary = "Get all available PGs in a city")
    public ResponseEntity<List<PgPlace>> getPgPlaceByCity(@PathVariable String city) {
        return new ResponseEntity<>(pgPlaceService.getPgPlaceByCity(city), HttpStatus.OK);
    }

    @GetMapping("/locality/{locality}")
    @Operation(summary = "Get all available PGs in a locality")
    public ResponseEntity<List<PgPlace>> getPgPlaceByLocality(@PathVariable String locality) {
        return new ResponseEntity<>(pgPlaceService.getPgPlaceByLocality(locality), HttpStatus.OK);
    }

    @GetMapping("/{pgId}")
    @Operation(summary = "Get PG details by PG ID")
    public ResponseEntity<PgPlace> getPgById(@PathVariable Long pgId) {
        return new ResponseEntity<>(pgPlaceService.getPgPlaceDetailsById(pgId), HttpStatus.OK);
    }

    @GetMapping("/owner/{pgId}")
    @Operation(summary = "Get owner details of a PG if available")
    public ResponseEntity<Owner> getOwnerDetailsByPgId(@PathVariable Long pgId) {
        return new ResponseEntity<>(pgPlaceService.getOwnerDetailsByPgId(pgId), HttpStatus.OK);
    }
}
