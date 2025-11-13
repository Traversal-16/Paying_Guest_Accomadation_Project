package com.test.service;

import java.util.List;

import com.test.entity.Admin;
import com.test.entity.Owner;
import com.test.entity.PgPlace;
import com.test.entity.Tenant;

public interface AdminService {
	
	Admin saveAdmin (Admin a);
	List<Admin> getAllAdmins ();
	List<Owner> getAllOwners ();
	List<PgPlace> getAllPgPlaces ();
	List<Tenant> getAllTenants ();
	void deleteOwner (Long id);
	void deleteTenant (Long id);

}
