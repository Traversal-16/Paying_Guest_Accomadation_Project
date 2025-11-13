package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.entity.Tenant;
import com.test.service.TenantService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name="Tenant Controller")
@RequestMapping("api/v1/tenant")
public class TenantController 
{
	@Autowired
	private TenantService tenantService;
	
	
	@PostMapping("/save")
	@Operation(summary="REGISTER TENANT")
	public ResponseEntity<Tenant> saveTenant (@RequestBody Tenant t)
	{
		return new ResponseEntity<>(tenantService.saveTenant(t),HttpStatus.CREATED);
	}
	
	
	@GetMapping("/pg/city/{city}")
	@Operation(summary="GET AVAILABLE PG IN CITY")
	public ResponseEntity<List<PgPlace>> getPgPlacesInCity (@PathVariable String city)
	{
		return new ResponseEntity<>(tenantService.getAllPgPlaceAvailableInCity(city),HttpStatus.OK);
	}
	
	@GetMapping("/pg/locality/{locality}")
	@Operation(summary="GET AVAILABLE PG IN LOCALITY")
	public ResponseEntity<List<PgPlace>> getPgPlacesInLocality (@PathVariable String locality)
	{
		return new ResponseEntity<>(tenantService.getAllPgPlaceAvailableInLocality(locality),HttpStatus.OK);
	}
	
	@GetMapping("/pg/{pgId}")
	@Operation(summary="GET PG DETAILS BY pgId")
	public ResponseEntity<PgPlace> getPgPlaces (@PathVariable Long pgId)
	{
		return new ResponseEntity<>(tenantService.getPgPlaceById(pgId),HttpStatus.OK);
	}
	
	@GetMapping("/pg/owner/{pgId}")
	@Operation(summary="GET PG OWNER DETAILS BY pgId")
	public ResponseEntity<Owner> getOwnerDetails (@PathVariable Long pgId)
	{
		return new ResponseEntity<>(tenantService.getOwnerBypgId(pgId),HttpStatus.OK);
	}
	
	@PutMapping("{tenantId}/pg/{pgId}")
	@Operation(summary="GET PG DETAILS BY pgId")
	public ResponseEntity<Tenant> optForPg (@PathVariable Long tenantId,@PathVariable Long pgId)
	{
		return new ResponseEntity<>(tenantService.optForPg(tenantId, pgId),HttpStatus.OK);
	}
}
