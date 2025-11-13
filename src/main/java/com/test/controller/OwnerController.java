package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.service.OwnerService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name="Owner Controller")
@RequestMapping("api/v1/owners")
public class OwnerController 
{
	@Autowired
	private OwnerService ownerService;
	
	@PostMapping("/save")
	@Operation(summary="SAVE OWNER")
	public ResponseEntity<Owner> saveOwner(@RequestBody Owner o)
	{
		return new ResponseEntity<>(ownerService.saveOwner(o),HttpStatus.CREATED);
	}
	
	@PostMapping("{ownerId}/places/add")
	@Operation(summary="ADD PgPLACE BY OWNERID")
	public ResponseEntity<PgPlace> addPlace(@PathVariable Long ownerId,@RequestBody PgPlace pg)
	{
		return new ResponseEntity<>(ownerService.addPlaceByOwner(ownerId, pg),HttpStatus.CREATED);
	}
	
	@GetMapping("{ownerId}/places")
	@Operation(summary="LIST ALL PGS OF OWNER ownerId")
	public ResponseEntity<List<PgPlace>> listPgPlaces(@PathVariable Long ownerId)
	{
		return new ResponseEntity<>(ownerService.getAllPgPlacesByOwnerId(ownerId),HttpStatus.OK);
	}
	
	@PutMapping("{ownerId}/places/changeStatus/{pgId}")
	@Operation(summary="CHANGE STATUS OF PG USING ownerId and pgId")
	public ResponseEntity<String> changeStatus (@PathVariable Long ownerId,@PathVariable Long pgId)
	{
		ownerService.changeStatusOfPg(ownerId, pgId);
		return new ResponseEntity<>("STATUS CHANGED SUCCESSFULLY",HttpStatus.OK);
	}
	
	@PutMapping("{ownerId}/places/edit")
	@Operation(summary="EDIT PLACE DETAILS BY ownerId")
	public ResponseEntity<PgPlace> editPgPlace(@PathVariable Long ownerId,@RequestBody PgPlace pg)
	{
		return new ResponseEntity<>(ownerService.editPgPlaceByOwner(ownerId, pg),HttpStatus.OK);
	}
	
	@DeleteMapping("{ownerId}/places/delete/{pgId}")
	@Operation (summary="DELETE PGPLACE pgId OWNED BY OWNER ownerID")
	public ResponseEntity<String> deletePgplace (@PathVariable Long ownerId,@PathVariable Long pgId)
	{
		ownerService.deletePgPlaceByOwner(ownerId, pgId);
		return new ResponseEntity<>("DELETED SUCCESSFULLY",HttpStatus.OK);
	}
}
