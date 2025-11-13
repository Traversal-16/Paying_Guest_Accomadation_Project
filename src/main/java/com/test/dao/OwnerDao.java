package com.test.dao;

import java.util.List;

import com.test.entity.Owner;

public interface OwnerDao {
	
	Owner saveOwner (Owner o);
	Owner getOwnerById (Long id);
	List<Owner> getAllOwners ();
	void deleteOwner (Long id);
}
