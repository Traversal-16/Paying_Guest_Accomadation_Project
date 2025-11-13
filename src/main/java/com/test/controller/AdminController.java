package com.test.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.test.entity.Admin;
import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.entity.Tenant;
import com.test.service.AdminService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

@RestController
@Tag(name="Admin Controller")
@RequestMapping("api/v1/admin/")
public class AdminController 
{
	@Autowired
	private AdminService adminService;
	
	@PostMapping("/save")
	@Operation(summary="Save Admin")
	public ResponseEntity<Admin> saveAdmin (@RequestBody Admin a)
	{
		return new ResponseEntity<>(adminService.saveAdmin(a),HttpStatus.CREATED);
	}
	
	@GetMapping("/list")
	@Operation(summary="Get All Admin")
	public ResponseEntity<List<Admin>> getAdmins ()
	{
		return new ResponseEntity<>(adminService.getAllAdmins(),HttpStatus.OK);
	}
	
	@GetMapping("/owners")
	@Operation(summary="Get All Owner")
	public ResponseEntity<List<Owner>> getOwners ()
	{
		return new ResponseEntity<>(adminService.getAllOwners(),HttpStatus.OK);
	}
	
	@GetMapping("/PgPlaces")
	@Operation(summary="Get All PgPlaces")
	public ResponseEntity<List<PgPlace>> getPgPlaces ()
	{
		return new ResponseEntity<>(adminService.getAllPgPlaces(),HttpStatus.OK);
	}
	
	@GetMapping("/Tenants")
	@Operation(summary="Get All Tenants")
	public ResponseEntity<List<Tenant>> getTenants ()
	{
		return new ResponseEntity<>(adminService.getAllTenants(),HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteOwner/{id}")
	@Operation(summary = "Delete Owner By Id")
	public ResponseEntity<String> deleteOwner(@PathVariable Long id) {
	    adminService.deleteOwner(id);
	    return new ResponseEntity<>("OWNER DELETED SUCCESSFULLY", HttpStatus.OK);
	}
	
	@DeleteMapping("/deleteTenant/{id}")
	@Operation(summary = "Delete Tenant By Id")
	public ResponseEntity<String> deleteTenant(@PathVariable Long id) {
	    adminService.deleteTenant(id);
	    return new ResponseEntity<>("TENANT DELETED SUCCESSFULLY", HttpStatus.OK);
	}

}
